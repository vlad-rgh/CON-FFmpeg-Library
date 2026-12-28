# CON — FFmpeg Library

<img src="assets/icon.png" width="96" alt="Green cat">

Optional Windows x64 decoder for [Creator of Masterpieces](https://github.com/vlad-rgh/CreatorOfMasterpieces) 0.5.0+ on Mindustry 160.9 desktop. Author **con**.

Дополнительный декодер MP4 для [Creator of Masterpieces](https://github.com/vlad-rgh/CreatorOfMasterpieces) версии 0.5.0 и новее. Работает в Windows x64 с Mindustry 160.9 для ПК. Автор — **con**.

## Installation / Установка

Download **CON-FFmpeg-Library.jar** from [Releases](https://github.com/vlad-rgh/CON-FFmpeg-Library/releases), import it through Mods and restart Mindustry. Open Create a Masterpiece and check the MP4 status. Try [sample.mp4](tests/sample.mp4). System FFmpeg takes priority.

Скачай **CON-FFmpeg-Library.jar** из [раздела Releases](https://github.com/vlad-rgh/CON-FFmpeg-Library/releases), импортируй через «Модификации» и перезапусти игру. В редакторе проверь строку MP4 под кнопкой выбора файла. Попробуй открыть [тестовое видео](tests/sample.mp4). Если уже установлен системный FFmpeg, он используется первым. Для картинок, GIF и готовых схем библиотека не нужна.

## Build and verification / Сборка и проверка

The source archive contains no executable. GitHub Actions compiles the MP4 decoder on Ubuntu with MinGW, packages the JAR, then runs tests/Smoke.java on Windows x64. Only use the CON-FFmpeg-Windows-x64 artifact after both jobs pass. The test extracts the embedded executable and expects 24 frames at 160 × 90. For a manual build use the commands in .github/workflows/build.yml with JDK 17. The mod extracts FFmpeg to a private temporary directory on first use and requests cleanup at exit.

В архиве исходников нет готового декодера. GitHub Actions собирает его в Ubuntu с помощью MinGW, упаковывает в JAR и запускает проверку `tests/Smoke.java` в Windows x64. Используй архив `CON-FFmpeg-Windows-x64` после успешного завершения обеих задач. Проверка извлекает декодер и ожидает 24 кадра размером 160×90 пикселей.

Для ручной сборки установи JDK 17 и выполни команды из [сценария сборки](.github/workflows/build.yml). При первом запуске декодера мод извлекает FFmpeg в отдельную временную папку и запрашивает её удаление при выходе.

## FFmpeg

This project uses [FFmpeg](https://ffmpeg.org/) 7.1.6, built from unmodified upstream sources with a limited codec set. FFmpeg licensing files and build.sh are included in the generated JAR. Keep the corresponding source tarball and build.sh alongside the JAR when preparing a release. Review distribution terms before publishing. See [FFmpeg licensing](https://ffmpeg.org/legal.html).

В проекте используется [FFmpeg](https://ffmpeg.org/) 7.1.6 с ограниченным набором кодеков. Сборка использует оригинальные исходники без изменений. В JAR входят файлы лицензий FFmpeg и скрипт `build.sh`. При подготовке релиза положи рядом с JAR архив исходников соответствующей версии FFmpeg и `build.sh`. Перед публикацией ознакомься с [условиями распространения FFmpeg](https://ffmpeg.org/legal.html).

[Report a problem / Сообщить об ошибке](https://github.com/vlad-rgh/CreatorOfMasterpieces/issues/new?template=bug.md)
