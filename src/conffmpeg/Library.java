package conffmpeg;

import mindustry.mod.Mod;
import java.nio.file.*;
import java.io.*;
import java.util.*;

public final class Library extends Mod {
    private Path cached;
    public boolean supported(){
        String arch=System.getProperty("os.arch","").toLowerCase(Locale.ROOT);
        return File.separatorChar=='\\' && (arch.equals("amd64") || arch.equals("x86_64"))
            && Library.class.getResource("/conffmpeg/win64/ffmpeg.exe")!=null;
    }
    public synchronized String executable() throws IOException {
        if(!supported())throw new IOException("Windows x64 required");
        if(cached==null || !Files.isRegularFile(cached))cached=extract();
        return cached.toString();
    }
    static Path extract() throws IOException {
        try(var in=Library.class.getResourceAsStream("/conffmpeg/win64/ffmpeg.exe")){
            if(in==null)throw new IOException("Missing FFmpeg resource");
            Path dir=Files.createTempDirectory("CON-FFmpeg-");
            dir.toFile().deleteOnExit();
            Path exe=dir.resolve("ffmpeg.exe");
            exe.toFile().deleteOnExit();
            Files.copy(in,exe);
            return exe;
        }
    }
}
