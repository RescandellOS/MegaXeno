import javax.swing.*;
import java.io.File;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class kernel {
    //kernel_fake
    //power management
    //functions
    public static void power_shutdown(){
        try {
            Runtime.getRuntime().exec("shutdown -s -t 0");
        }catch (Exception err_ker){
            while (true){
                JOptionPane.showMessageDialog(null,"Error with power\n"+err_ker.getMessage());
            }
        }
    }
    public static void power_restart(){
        try {
        Runtime.getRuntime().exec("shutdown -r");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Error with power:"+e.getMessage());
        }

    }
    //info
InetAddress adres = InetAddress.getLocalHost();
    FileSystem fil = FileSystems.getDefault();
    File desk_file = new File(fil.getPath("VirtualStorage").toString()).getAbsoluteFile();
    File[] INFO_TEXT = desk_file.listFiles();
    int length = INFO_TEXT.length;
    LinkedList<String> info = new LinkedList<>();
    //reg
ArrayList<String> reg1 = new ArrayList<>();
public kernel() throws UnknownHostException {
    //info add
    info.add(System.getProperty("os.name"));
    info.add(System.getProperty("os.version"));
    info.add(System.getProperty("user.name"));
    info.add(adres.getHostAddress());
    //register load
    reg1.add("b45_90");
    reg1.add("br_40_5");
    reg1.add("non12_3");
}
    public static void main(String[] args) throws UnknownHostException {
    while(true) {
        Scanner scan_kernel = new Scanner(System.in);
        int comm = scan_kernel.nextInt();
        kernel ker = new kernel();
        switch (comm) {
            case 1:
                power_shutdown();
                break;
            case 2:
                power_restart();
                break;
            case 3:
                for (File str : ker.INFO_TEXT) {
                    System.out.println(str);
                }
                break;
            case 4:
                System.out.println("Registers:");
                for (String str : ker.reg1) {
                    System.out.println(str);
                }
                break;
            default:
                System.out.println("Kernel don't find this command...");
                break;
        }
    }
    }
}

