# AFCAT 01/2027 Study Tracker (Native Android)

A simple native Android app and home-screen widget for tracking the 54 AFCAT Paper 1 topics.

## Features
- All 54 topics across English, General Awareness, Numerical Ability and Reasoning.
- Persistent completion state using Android SharedPreferences.
- Home-screen AppWidget showing overall percentage and subject-wise progress.
- Tap the widget to open the tracker and update checkboxes.

## Build the APK
1. Install Android Studio (recent stable version) and Android SDK Platform 35.
2. Open this folder (`AFCATStudyTracker`) in Android Studio.
3. Allow Gradle sync. The project uses Android Gradle Plugin 8.7.3.
4. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. Android Studio will create the APK under `app/build/outputs/apk/debug/`.

## Install and add the widget
1. Install the generated APK on your Android phone.
2. Open **AFCAT Study Tracker** once.
3. Long-press an empty area of your home screen.
4. Choose **Widgets**.
5. Find **AFCAT Study Tracker** or **AFCAT Progress** and drag it onto the home screen.
6. Resize the widget if desired.

## Notes
- Progress is stored locally on the device and is not uploaded anywhere.
- Uninstalling the app may remove its local progress.
- The widget opens the app when tapped; topic checkboxes are updated inside the app.
- Exam date shown in the tracker is 31 January 2027, based on the AFCAT 01/2027 notification details discussed in this conversation.


## Build the APK without Android Studio (GitHub Actions)
1. Sign in to GitHub and create a new **public or private repository**.
2. Upload all files from this project ZIP to the repository, including the hidden `.github` folder.
3. Open the repository's **Actions** tab. If prompted, enable Actions.
4. The workflow named **Build AFCAT Tracker APK** should run after the upload. If it does not, choose it and click **Run workflow**.
5. Open the completed workflow run. Under **Artifacts**, download `AFCAT-Study-Tracker-APK`.
6. Extract the downloaded artifact ZIP. It contains `app-debug.apk`.
7. Send `app-debug.apk` to your Android phone, open it, and allow installation from that source if Android asks.

The APK is built by GitHub's hosted Android/Gradle build environment. This project has not been compiled or device-tested in this chat.
