import java.io.File;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;

public class INFO_GEGER {
    FileSystem FILE_JOKE = FileSystems.getDefault();
    File byte_file = new File(FILE_JOKE.getPath("src").toString()).getAbsoluteFile();
    String[] list = byte_file.list();
    int length_file = list.length;
    public String name = "GegerNautV3";

    public static void main(String[] args) {
        System.out.println(new INFO_GEGER().name);
        System.out.println(new INFO_GEGER().length_file);
    }
}
