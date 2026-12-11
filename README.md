# Ad Skipper

Taps the "Skip" button on skippable YouTube ads, so you don't have to.

## Get the APK without a computer (phone only)

1. Create a free account at github.com and make a new repository (any name).
2. Upload ALL files and folders of this project to it (use "Add file" > "Upload files").
   Keep the folder structure, including the hidden `.github` folder.
3. Open the repository's **Actions** tab. The "Build APK" workflow starts by itself.
4. When it turns green, open the run and download **AdSkipper-APK** at the bottom.
   Unzip it to get `app-debug.apk`.
5. Install the APK on your phone.

## Turn it on

1. Open Ad Skipper and tap "Open Accessibility Settings".
2. Find Ad Skipper under Installed/Downloaded apps and turn it ON.
3. If the switch is greyed out (Android 13+): long-press the Ad Skipper app icon >
   App info > three dots (top right) > **Allow restricted settings**, then try again.

## Notes

- Works only in the YouTube app, only for ads with a Skip button, and only while the screen is on.
- The service is limited to `com.google.android.youtube` in
  `app/src/main/res/xml/accessibility_service_config.xml`.
- If YouTube changes its layout and skipping stops working, the button id in
  `SkipService.java` may need updating.
