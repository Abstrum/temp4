# Veloux (by schlerium)
1. Upload everything here to a GitHub repo, keeping the folders (including `.github`).
2. Open the Actions tab, pick "Build APK" (it also runs on every push).
3. Download the `veloux-apk` artifact, unzip, install.

The site lives in `app/src/main/assets/index.html`. Raise `versionCode` in `app/build.gradle` for updates.
Builds are signed with the key in the repo secrets `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS` and `KEY_PASSWORD`.
