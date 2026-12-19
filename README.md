# Smart Remote (starter)

This is a buildable Android starter project for a combined TCL TV + Haier AC remote.

## Important
The app currently provides the dashboard and connection guidance only. It does **not** yet control either device. Real control requires:
- TCL Android TV pairing / supported remote protocol and user authorization.
- An authorized Haier or Google Home integration for AC commands.

Do not treat the dashboard as a working remote until those integrations are implemented and tested.

## Build APK with GitHub Actions
1. Create a free GitHub account and a new empty repository.
2. Upload the contents of this folder to the repository (keep the `.github` folder).
3. Open **Actions** and allow workflows if GitHub asks.
4. Run **Build Android APK** (or push to `main`).
5. Download the `SmartRemote-debug-apk` artifact from the completed workflow run.
6. Extract `app-debug.apk` and install it on Android. You may need to allow installation from that browser/file manager.

This debug APK is for testing, not Play Store release.
