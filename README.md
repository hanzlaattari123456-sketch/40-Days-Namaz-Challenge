# 40-Day Salah Challenge — Android project

This is an offline Android Studio project with:
- Five prayers and four recording choices: On time, With Jamaat, Qaza, Missed.
- 40-day calendar and progress summary.
- Locally stored records (WebView local storage).
- Daily local Android notifications at reminder times chosen by the user.
- Green and gold theme.

## Build the APK
1. Install Android Studio on a computer and ensure Android SDK Platform 35 is installed.
2. Open this `Salah40DayAndroid` folder in Android Studio.
3. Allow Gradle sync to finish.
4. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. The debug APK will be at `app/build/outputs/apk/debug/app-debug.apk`.

## Important notes
- This environment did not include Android SDK/Gradle, so a compiled APK is not included. This is the complete Android Studio source project.
- Reminder times are manually configurable; they are not auto-calculated prayer times. Set them according to your local timetable.
- Android 13+ requires notification permission. The app asks on first launch.
- Android may delay inexact reminders to save battery.
- Records remain on this device and are not synced or backed up.

- Reminder schedules are restored after device reboot using saved local reminder settings.
