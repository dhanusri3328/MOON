# Amma Tailoring Book

<p align="center">
  <strong>அம்மா Tailoring Book</strong><br>
  Tamil + English offline Android tailoring shop manager
</p>

Amma Tailoring Book is a complete offline customer and payment ledger for a tailoring shop. It uses Jetpack Compose, Room database, MVVM architecture, and Android's local storage. It does not require an internet connection or a server.

## Download

[![Download Latest Release](https://img.shields.io/badge/Download-Latest%20APK-123F32?style=for-the-badge&logo=android&logoColor=white)](https://github.com/dhanusri3328/MOON/releases/latest/download/Amma-Tailoring-Book.apk)

Permanent latest-release download link:

**https://github.com/dhanusri3328/MOON/releases/latest/download/Amma-Tailoring-Book.apk**

The APK must be attached to each published GitHub Release with the filename `Amma-Tailoring-Book.apk`.

## Features

- Customer registration, editing, searching, details, and deletion
- Saree, jacket, lining jacket, pavadai, and nighty quantities with plus/minus controls
- Editable per-garment prices in Settings with automatic order total calculation
- Advance payment, calendar-selected delivery date, and notes
- Multiple payments with payment date and history
- Automatic remaining balance: `total amount - total paid`
- Dashboard for customers, clothes, orders, receipts, pending balance, today's collection, and monthly income
- Month-wise reports and previous-month navigation
- Room/SQLite offline database
- Database backup and restore
- Tamil and English interface labels
- Dark-green and cream tailoring theme

## Android Requirements

- Android 8.0 (API 26) or newer
- Approximately 100 MB free storage
- Unknown-sources permission for APK installation only

## Install the APK

1. Open the latest release download link on the Android phone.
2. Download `Amma-Tailoring-Book.apk`.
3. Open the downloaded APK.
4. If Android shows **Install blocked**, allow installation from the current browser or file manager.
5. Tap **Install**, then **Open**.

Updates are installed by opening the newer APK signed with the same release signing key. Android may ask for confirmation before replacing the existing app.

## Data and Updates

Customer and payment data is stored in the app-private Room database:

`amma_tailoring_book.db`

Normal app updates do not delete this database. New APKs must keep the same Android application ID (`com.amma.tailoring`) and database schema must use explicit Room migrations for future table or column changes.

The app intentionally does not use destructive Room migration fallbacks. Before changing a database schema, add a migration from the previous Room database version to the new version.

Use **Backup** inside the app to export a copy of the database to the phone's selected storage location. Use **Restore** only with a valid backup created by this app, then restart the app.

## Development

### Requirements

- Android Studio Ladybug or newer
- JDK 17
- Android SDK 35
- Android 8.0 or newer device/emulator

### Run locally

```powershell
cd .\AmmaTailoringBook
.\gradlew assembleDebug
.\gradlew installDebug
```

Open the project in Android Studio and run the `app` configuration.

### Tests

```powershell
cd .\AmmaTailoringBook
.\gradlew test
```

### Debug APK

```powershell
.\gradlew assembleDebug
```

Output:

`app/build/outputs/apk/debug/app-debug.apk`

### Release APK

The release build supports signing through environment variables or ignored local properties:

- `ANDROID_KEYSTORE_PATH`
- `ANDROID_KEYSTORE_PASSWORD`
- `ANDROID_KEY_ALIAS`
- `ANDROID_KEY_PASSWORD`

For a local signed build:

```powershell
.\gradlew assembleRelease
```

Output:

`app/build/outputs/apk/release/app-release.apk`

Never commit `.jks`, `.keystore`, passwords, or `local.properties` to GitHub.

## GitHub Release Automation

The workflow in `.github/workflows/release.yml` builds and attaches `Amma-Tailoring-Book.apk` when a GitHub Release is published.

Configure these repository secrets before publishing:

| Secret | Purpose |
|---|---|
| `ANDROID_KEYSTORE_BASE64` | Base64-encoded release keystore |
| `ANDROID_KEYSTORE_PASSWORD` | Keystore password |
| `ANDROID_KEY_ALIAS` | Signing key alias |
| `ANDROID_KEY_PASSWORD` | Signing key password |

Create the keystore encoding locally:

```powershell
[Convert]::ToBase64String([IO.File]::ReadAllBytes("C:\secure\amma-tailoring-release.jks"))
```

Copy the output into `ANDROID_KEYSTORE_BASE64` only. Do not paste a keystore or password into source files.

Publishing a release with tag `v1.1.0` will produce a downloadable asset named `Amma-Tailoring-Book.apk`.

## Release Process

1. Update `versionCode` and `versionName` in `app/build.gradle.kts`.
2. Commit and push the source.
3. Configure the signing secrets once in GitHub repository settings.
4. Create and publish a GitHub Release.
5. Wait for the **Build and publish release APK** workflow.
6. Download the APK from the release asset or use the permanent latest-release link above.

## Project Structure

```text
AmmaTailoringBook/
├── app/src/main/java/com/amma/tailoring/
│   ├── data/database/
│   ├── data/entity/
│   ├── data/repository/
│   ├── ui/
│   ├── viewmodel/
│   ├── navigation/
│   └── utils/
├── app/src/main/res/
├── .github/workflows/release.yml
├── build.gradle.kts
└── settings.gradle.kts
```

## License

See `LICENSE` in the repository root.
