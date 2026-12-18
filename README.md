# ChairQuote • Android prototype

Open app/src/main/assets/index.html in Chrome for a local preview. Data stays in that browser profile if local storage is supported. Use sample information. This version estimates prices in USD and does not process deposits.

## Build a test APK online

This archive contains source. To use the optional manual GitHub Actions workflow, extract the archive and commit its contents, including the hidden .github directory, to the root of a private GitHub repository. Check any Actions usage charges first. Open Actions, select ChairQuote test build and choose Run workflow. A successful run produces a downloadable ChairQuote-test archive with a debug APK and a browser screenshot. This workflow has not yet been run. Never submit the debug build to Google Play. Use the signed release steps below for production.

## Try a repeat appointment

Enter 2.5 hours, a $50 rate, $25 supplies, $5 extras, $10 other costs and a 20% deposit. Save to My service menu as Festival braids. Enter a business name, save the quote, then reset. Find Festival braids in the menu and tap Use. Check for a $155 total, $31 deposit, $124 balance and $48 per hour. Preview the message. Verify your business name appears and the hourly earnings stay private. Test sharing on Android and cancel before sending. Verify deletion in both Saved and My service menu. Browser preview storage is separate from the installed app.

## Test demand first

Ask five independent braiders to recreate their last three quotes. Ask what they normally charge, where they lost time, and which expenses they forgot. Let them use the calculator without coaching. After a week, ask how many quotes they actually sent. A suggested go/no-go rule is at least three repeat users and two willing to pay $4.99 once. If they decline, ask what they used instead before building more. These are experimental goals.

## Rebuilding version 1.1
This release was built with Android SDK platform 36, build tools 36.0.0, JDK 21 and bundletool 1.18.2. For the direct Linux build put the extracted build tools in android-16, platform in android-36 and bundletool-all in bundle.jar at this project root. Run bash build-release.sh in a clean checkout. It builds an unsigned bundle. Alternatively use Android Studio with Gradle 8.11.1 and JDK 17. Run node test.cjs for the calculator tests.
Increase the version code above 2 for updates in app/build.gradle and build-release.sh. Sign via Android Studio or jarsigner using your separately stored upload key, alias chairquote-upload. Do not commit keys or passwords. Test with an internal Play release before launching. Check saving, deleting, rotation, keyboard insets, clipboard, Android sharing, and the in-app privacy policy.
