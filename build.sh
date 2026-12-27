#!/usr/bin/env bash
set -euo pipefail
mkdir -p build/classes/conffmpeg/win64 dist
javac --release 17 -proc:none -sourcepath '' -cp build/dependencies.jar -d build/classes src/conffmpeg/Library.java
(
 cd build/ffmpeg
 ./configure --target-os=mingw32 --arch=x86_64 --enable-cross-compile \
   --cross-prefix=x86_64-w64-mingw32- --disable-autodetect --disable-network \
   --disable-doc --disable-debug --disable-ffplay --disable-ffprobe --disable-everything \
   --enable-ffmpeg --enable-static --disable-shared --enable-w32threads \
   --enable-protocol=file,pipe --enable-demuxer=mov --enable-muxer=image2pipe \
   --enable-decoder=h264,hevc,mpeg4,mjpeg,vp9,av1 --enable-parser=h264,hevc,mpeg4video,mjpeg,vp9,av1 \
   --enable-encoder=ppm --enable-filter=fps,scale,format,trim,null,buffer,buffersink,transpose,hflip,vflip,rotate,setsar \
   --extra-ldflags=-static
 make -j2 ffmpeg.exe
 cp ffmpeg.exe ../classes/conffmpeg/win64/
)
cp build/ffmpeg/COPYING.LGPLv2.1 build/classes/
cp build/ffmpeg/LICENSE.md build/classes/FFmpeg-LICENSE.md
cp build.sh build/classes/
jar --create --file dist/CON-FFmpeg-Library.jar mod.hjson -C assets icon.png -C build/classes .
