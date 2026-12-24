# Troubleshooting

Common problems and practical checks. Start with the first check in each section.

## Gradle sync fails

- Confirm Android Studio is up to date and the JDK bundled with it is selected.
- Check your internet connection; Gradle must download dependencies on first sync.
- Invalidate caches and restart Android Studio if sync keeps failing.
- If an SDK version is missing, install it from the SDK Manager.

## App shows a blank page

- Open the same URL in a phone browser; if it fails there, the site is the problem.
- Check the device has internet and the app has network permission.
- Confirm the website uses HTTPS; plain HTTP may be blocked as cleartext.
- Clear the app cache and try again.

## File upload not working

- Grant the app storage/media permission when Android asks.
- Test with a small image first; very large files may be rejected by the server.
- Check the website's upload form works in a desktop browser.

## Downloads not starting

- Confirm the download link is a direct file link, not a redirect to a login page.
- Check free storage space on the device.
- Look in the Downloads folder; the file may have saved without a notification.

## Fullscreen video issues

- Rotate the device; some players only go fullscreen in landscape.
- Update Android System WebView from the Play Store.
- Test the same video in the phone browser to compare.

## Offline screen appears

- This screen shows when there is no connection; reconnect and pull to refresh.
- If you are online and it still shows, toggle airplane mode off and on.
- Restart the app to force a fresh connection check.
