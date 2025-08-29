import java.io.File;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;

public class checking {
    public checking(){
        FileSystem file = FileSystems.getDefault();
        File prov_chk = new File(file.getPath("src").toString()).getAbsoluteFile();
        String[] tir = prov_chk.list();
        for(String tr:tir){
            System.out.println(tr);
        }

        System.out.println("---");
        new Thread(()->{
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            File prov_chk1 = new File(file.getPath("src","images").toString()).getAbsoluteFile();
            String[] tir1 = prov_chk1.list();
            for(String tr1:tir1){
                System.out.println(tr1);
            }
            System.out.println("---");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            File prov_chk2 = new File(file.getPath("src","fonts").toString()).getAbsoluteFile();
           File[] tir2 = prov_chk2.listFiles();
            for(File tr2:tir2){
                System.out.println(tr2);
                if (tr2.getName().equalsIgnoreCase("Faithful.ttf")){
                    System.out.println("dddddddd");
                }else {
                    System.out.println("aaaaa");
                }
            }
            System.out.println("---");

        }).start();
    }

    public static void main(String[] args) {
        checking chk = new checking();
    }
}