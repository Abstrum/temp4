package com.schlerium.play;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.*;
import android.content.pm.PackageManager;
import java.util.Calendar;

/** Light icon from 6 AM to 6 PM, dark icon the rest of the time. */
public class IconReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent i) { apply(c); schedule(c); }

    static void apply(Context c) {
        int h = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
        boolean day = h >= 6 && h < 18;
        // enable the new one first so there is always a launcher entry
        set(c, day ? "DayIcon" : "NightIcon", true);
        set(c, day ? "NightIcon" : "DayIcon", false);
    }

    private static void set(Context c, String name, boolean on) {
        c.getPackageManager().setComponentEnabledSetting(
                new ComponentName(c, c.getPackageName() + "." + name),
                on ? PackageManager.COMPONENT_ENABLED_STATE_ENABLED : PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
                PackageManager.DONT_KILL_APP);
    }

    static void schedule(Context c) {
        Calendar next = Calendar.getInstance();
        int h = next.get(Calendar.HOUR_OF_DAY);
        if (h >= 18) next.add(Calendar.DATE, 1);
        next.set(Calendar.HOUR_OF_DAY, h >= 6 && h < 18 ? 18 : 6);
        next.set(Calendar.MINUTE, 0);
        next.set(Calendar.SECOND, 5);
        PendingIntent p = PendingIntent.getBroadcast(c, 0, new Intent(c, IconReceiver.class),
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        c.getSystemService(AlarmManager.class).setAndAllowWhileIdle(AlarmManager.RTC, next.getTimeInMillis(), p);
    }
}
