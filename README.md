# 觀象

An Android icon pack of classical Chinese objects, drawn in the even strokes of seal script
with a touch of cinnabar. Made for the home screen [時憲書](https://github.com/kyrenaios/shixian).
設卦觀象: the sages set out the figures and observed the images (易·繫辭).

![Forty of the icons and the fifteen category characters, on paper and on stone](screenshots/icons.webp)

Each icon is an object that does what the app does. Messages are a poem on a red leaf, sent
down the palace moat to a stranger; the e-reader is a bag of fireflies, by which Che Yin read
when he could not pay for lamp oil. Open 觀象 to see what every icon is, and why.

- 192 app icons, among them many of the apps most used in China; more will follow
- 15 category icons, one seal character each, for folders and drawers
- Ink on paper by day, bone on stone by night, if your launcher follows the system theme
- No permissions, works offline

## Install

You need Android 12 or later. Get the APK from
[Releases](https://github.com/kyrenaios/guanxiang/releases) and open it. The official way to
use it is with the launcher [時憲書](https://github.com/kyrenaios/shixian), which finds it by
itself.

An app without an icon keeps its own. To ask for one, open an
[issue](https://github.com/kyrenaios/guanxiang/issues) with the app's name and its package name.

## Build

You need JDK 17 and the Android SDK, platform 36.

```
./gradlew assembleDebug
```

Names, explanations and drawings are in `icons.py`, and the components they belong to in
`components.txt`. After a change run `python3 generate.py`. It needs fontTools, rsvg-convert,
ImageMagick and potrace, and a checkout of 時憲書 in the folder `shixian` beside this one, for the seal font. Icons you want only for yourself go in the folder `local`, which git
ignores: `python3 generate.py --local` adds `local/extra.py` and `local/components.txt`.

## Licences

The code and the drawings are under the [MIT licence](LICENSE). The category characters are
set in [崇羲篆體](https://xiaoxue.iis.sinica.edu.tw/chongxi/), © 2022 Academia Sinica,
[CC BY-ND 3.0 TW](https://creativecommons.org/licenses/by-nd/3.0/tw/) or later. App names and
trademarks belong to their owners, who have nothing to do with this project.
