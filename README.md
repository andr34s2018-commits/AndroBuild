# AndroBuild

AndroBuild is an Android APK build service concept. Users will be able to authenticate, upload an Android project ZIP, start a build, and download the resulting APK.

## Planned user flow

1. Sign in with Google, Apple, or Microsoft.
2. Upload an Android project ZIP.
3. Start **Build APK**.
4. Track the GitHub Actions build.
5. Download the APK to `Download/AndroBuild/` on Android.

## Build engine

The GitHub Actions workflow in `.github/workflows/build-apk.yml` accepts a ZIP URL, extracts an Android Gradle project, runs the Gradle assemble task, and stores APK outputs as a workflow artifact. A release can optionally be created by supplying a release tag.

The workflow runs project build scripts on an ephemeral GitHub-hosted runner. Do not provide untrusted projects with repository secrets.

## Important setup still required

- OAuth provider setup for Google, Apple, and Microsoft.
- A secure authentication and upload backend (for example, Supabase or Firebase).
- A backend service that requests workflow runs and supplies short-lived ZIP download URLs.
- Android client integration for authenticated uploads, build status, and saving APKs under `Download/AndroBuild/`.

OAuth credentials and backend secrets must be configured by the repository owner; they are intentionally not hard-coded here.

## Current status

Initial repository scaffold. The build workflow is ready for manual testing with a publicly accessible ZIP URL.
