import conffmpeg.Library;
import java.io.*;
public class Smoke {
    public static void main(String[] args) throws Exception {
        Library library=new Library();
        String path=library.executable();
        if(!path.equals(library.executable()))throw new IOException("Unstable path");
        Process p=new ProcessBuilder(path,"-nostdin","-v","error","-protocol_whitelist","file",
            "-f","mov","-i","tests/sample.mp4","-map","0:v:0","-an","-vf",
            "fps=12,scale=w='min(iw,480)':h='min(ih,480)':force_original_aspect_ratio=decrease:flags=lanczos",
            "-frames:v","121","-c:v","ppm","-f","image2pipe","pipe:1").redirectError(ProcessBuilder.Redirect.INHERIT).start();
        try(var in=p.getInputStream()){
            for(int i=0;i<24;i++){
                if(!new String(in.readNBytes(14),java.nio.charset.StandardCharsets.US_ASCII).equals("P6\n160 90\n255\n"))
                    throw new IOException("PPM header, frame "+i);
                in.skipNBytes(160*90*3);
            }
            if(in.read()!=-1 || p.waitFor()!=0)throw new IOException("Unexpected video output");
        }finally{p.destroyForcibly();}
        System.out.println("Windows x64: 24 frames OK");
    }
}
