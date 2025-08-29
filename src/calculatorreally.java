
import java.awt.*;
import java.io.*;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;

public class calculatorreally  {
    public void run() {
        FileSystem files = FileSystems.getDefault();
       Desktop opencalc = Desktop.getDesktop();
        try {
            opencalc.open(new File(files.getPath("src","programX64_totalDataRec","Calculator.exe").toString()).getAbsoluteFile());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {

        calculatorreally cal = new calculatorreally();
        cal.run();


    }


}