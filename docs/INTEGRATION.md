# Host integration contract

| Field | Value |
| --- | --- |
| Saver ID | `enamel-bloom` |
| Repository | `jeremykenedy/enamel-bloom` |
| Package | `com.jeremykenedy.enamelbloom` |
| Dream | `com.jeremykenedy.enamelbloom/.BloomDreamService` |
| Settings | `com.jeremykenedy.enamelbloom/.SettingsActivity` |
| APK | `enamel-bloom.apk` |
| Checksum | `enamel-bloom.apk.sha256` |
| Preview | `res/drawable-nodpi/screensaver_preview.jpg` |
| Schema | `content://com.jeremykenedy.enamelbloom.settings/schema` |
| Values | `content://com.jeremykenedy.enamelbloom.settings/settings` |

Use [the 1.0.0 release](https://github.com/jeremykenedy/enamel-bloom/releases/tag/v1.0.0) and verify the APK against its checksum. The signing certificate SHA256 is `4a059f80410cb8327aa448b3cbbe51c83a5f0b1e5ed75e072f43a2545f9b47b1`.

Query the provider for accepted values, then write one key at a time. Settings apply when the next preview or dream begins.

```sh
adb -s YOUR_TV_IP:5555 shell content query --uri content://com.jeremykenedy.enamelbloom.settings/schema
adb -s YOUR_TV_IP:5555 shell content update --uri content://com.jeremykenedy.enamelbloom.settings/settings --bind key:s:palette --bind value:s:peacock
```

The provider exposes only visual preferences. Fire TV UI discovers the installed DreamService independently of its download catalog. For a new catalog pin, check the exact release size and digest, regenerate the preview from the reviewed scene, and verify selection, preview and Back on TV. The Toolkit registry uses the same ID, component and APK name.

The preview activity is `com.jeremykenedy.enamelbloom/.PreviewActivity`. API 23 is the minimum. The Apache-2.0 release APK has 95141 bytes. Its SHA-256 digest is `9acaf8137b27a7f3a0fefaa245514962d339bad64507c4cfc8885a33a08b690b`.
