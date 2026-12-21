# GM University Smart Campus – Android Studio project

## Open and build
1. Install Android Studio (current stable version) and Android SDK Platform 35.
2. Open this folder in Android Studio.
3. Allow Gradle sync and install any requested SDK/build tools.
4. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. The debug APK is normally created at `app/build/outputs/apk/debug/app-debug.apk`.

## Included
- Java Android app, package `com.gmu.smartcampus`
- 4,000 generated demonstration student records
- Student search and add-student screen
- Attendance dashboard and low-attendance list
- Parent dashboard with student lookup by USN
- Navigation screens for campus, academic, maintenance, communication, payment and admin modules
- Black and copper visual theme

## Important limitations
This is a starter/demo project. Generated student names and attendance/marks are sample data, not real university records. Data is held in memory and resets when the app process is restarted. Parent lookup is not authenticated; do not use it with real student data. Payment gateways, SMS/email/push delivery, video conferencing, automated technician assignment, SLA timers, timetable conflict engine, CGPA allocation, inventory alerts, PDF/Excel exports, multi-campus access and audit logging require backend services, credentials and further implementation. No production security or live integrations are included.

The project source is provided; an APK has not been compiled in this environment.
