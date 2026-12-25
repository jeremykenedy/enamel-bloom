<p align="center">
  <a href="https://github.com/jeremykenedy/enamel-bloom#gh-light-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-light.471178b92ab3.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-light.5798549e1f00.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-light.ca8c139b8fa2.svg"><img src="art/banner-light.929a5f14898f.svg#gh-light-mode-only" alt="Enamel Bloom" width="800"></picture></a>
  <a href="https://github.com/jeremykenedy/enamel-bloom#gh-dark-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-dark.30aff35cb892.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-dark.5bac8da987b1.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-dark.9905ec14fe0f.svg"><img src="art/banner-dark.d19f9fde54cf.svg#gh-dark-mode-only" alt="Enamel Bloom" width="800"></picture></a>
</p>

<p align="center">Liquid enamel and gilded seams.</p>

<p align="center"><strong><a href="https://github.com/jeremykenedy/fire-tv-toolkit#desktop-app">Install with Fire TV Toolkit</a></strong><br>Download Toolkit for macOS, Windows or Linux, connect your TV and open <a href="https://github.com/jeremykenedy/fire-tv-toolkit/blob/main/docs/DESKTOP.md#install-all-screensavers">Screensavers</a>.</p>

<p align="center">
  <a href="https://github.com/jeremykenedy/enamel-bloom/actions/workflows/ci.yml"><img src="https://github.com/jeremykenedy/enamel-bloom/actions/workflows/ci.yml/badge.svg" alt="Build and coverage"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-Apache_2.0-blue.svg" alt="Apache 2.0"></a>
</p>
<p align="center">
  <a href="https://github.com/jeremykenedy"><img src="https://img.shields.io/github/followers/jeremykenedy?label=Follow" alt="Follow on GitHub"></a>
  <a href="https://github.com/jeremykenedy/enamel-bloom/stargazers"><img src="https://img.shields.io/github/stars/jeremykenedy/enamel-bloom?label=Star" alt="Star on GitHub"></a>
  <a href="https://github.com/sponsors/jeremykenedy"><img src="https://img.shields.io/badge/Sponsor-GitHub-pink.svg" alt="Sponsor on GitHub"></a>
</p>

[Download Enamel Bloom 1.0.0](https://github.com/jeremykenedy/enamel-bloom/releases/tag/v1.0.0) and choose **Preview animation** to try it on your TV. If you enjoy it, please star this repository on GitHub.

[![Liquid enamel and gilded seams on Fire TV](art/screenshots/preview-firetv.png)](docs/CONFIGURATION.md)

## Table of contents

- [Features](#features)
- [Requirements](#requirements)
- [Installation](#installation)
- [Fire TV Toolkit](#fire-tv-toolkit)
- [Documentation](#documentation)
- [License](#license)

## Features

| Feature | What you can do | Guide |
| --- | --- | --- |
| Veins | Choose broad, regular or fine. | [Scene controls](docs/CONFIGURATION.md) |
| Palette | Switch between malachite, peacock and garnet. | [Colors](docs/CONFIGURATION.md) |
| Gold seams and flow | Use Veins to adjust the width of each band. Curl folds the layers more tightly than Drift. | [Controls](docs/CONFIGURATION.md) |
| Motion and lighting | Change the pace and brightness or randomize the next session. | [Settings](docs/CONFIGURATION.md) |

## Requirements

Android 6.0 (API 23) or newer with OpenGL ES 2.0. The installer needs Python 3 and ADB with an authorized TV connection. See the [device checks](docs/VERIFICATION.md) for measured results.

## Installation

Download [the APK and checksum](https://github.com/jeremykenedy/enamel-bloom/releases/tag/v1.0.0). From a checkout of this repository, the guided installer can also download and check the latest release.

```sh
python3 install.py --serial YOUR_TV_IP:5555
```

Open **Enamel Bloom** and choose **Preview animation**. Press Back to return. Use your TV's screensaver picker to make Enamel Bloom active. Installing it leaves the current screensaver and sleep timer in place.

Repeat the installer command to update without deleting preferences. Select another screensaver before uninstalling with `python3 install.py --serial YOUR_TV_IP:5555 --uninstall`. The installer does not change screensaver selection or TV timers. Uninstalling removes this app's preferences.

## Fire TV Toolkit

[Fire TV Toolkit](https://github.com/jeremykenedy/fire-tv-toolkit) provides guided ADB setup, screensaver installation, launcher choices, TV timers and supported settings protection.

```sh
git clone https://github.com/jeremykenedy/fire-tv-toolkit.git
cd fire-tv-toolkit
node setup.js
```

Use a Toolkit version that lists `enamel-bloom`. The install command also updates an existing copy. Select a different screensaver before removal.

```sh
firetv-screensavers --install=enamel-bloom --yes
firetv-set-screensaver --set=enamel-bloom --yes
firetv-screensavers --uninstall=enamel-bloom --yes --force
```

Fire TV UI discovers an installed protected DreamService and opens its app-owned settings. If your download catalog omits Enamel Bloom, use the standalone installer above.

## Documentation

- [Controls and screenshots](docs/CONFIGURATION.md)
- [Device checks](docs/VERIFICATION.md)
- [Build and tests](docs/BUILDING.md)
- [Integration guide](docs/INTEGRATION.md)
- [Release notes](docs/v1.0.0.md)

## License

Enamel Bloom is licensed under the [Apache License 2.0](LICENSE). See [NOTICE](NOTICE).
