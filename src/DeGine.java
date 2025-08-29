import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.URI;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;

public class DeGine {
 public DeGine(){
        FileSystem fold = FileSystems.getDefault();
        JFrame frame_language = new JFrame("DeGine IDE");
        frame_language.setVisible(true);
        frame_language.setLayout(null);
        frame_language.getContentPane().setBackground(new Color(0x1B1B1B));
        frame_language.setResizable(false);
        frame_language.setBounds(0,0,1300,700);

        JLabel MegaXeno_welcome = new JLabel("Welcome to DeGine IDE!");
        MegaXeno_welcome.setForeground(Color.blue);
        MegaXeno_welcome.setFont(new Font("Monospaced",Font.ITALIC,25));
        MegaXeno_welcome.setVisible(true);
        frame_language.getContentPane().add(MegaXeno_welcome);
        MegaXeno_welcome.setBounds(1300/2-150,0,400,100);

        JTextField field_console = new JTextField();
        field_console.setVisible(true);
        frame_language.getContentPane().add(field_console);
        field_console.setBorder(BorderFactory.createLineBorder(Color.gray));
        field_console.setBounds(0,200,frame_language.getWidth(),35);
       field_console.setFont(new Font("Monospaced",Font.BOLD,20));
       field_console.setBackground(new Color(0x0015FF));
        field_console.setForeground(new Color(0x000000));

        JButton play_script = new JButton(new ImageIcon(String.valueOf(new File(fold.getPath("src","image","start_script.png").toString()).getAbsoluteFile())));
        play_script.setVisible(true);
        frame_language.getContentPane().add(play_script);
        play_script.setBounds(1240,0,25,25);
        play_script.addActionListener(e->{
            String old = JOptionPane.showInputDialog(null,"Enter your old password");
            try {
                String input = field_console.getText();
                DataInputStream out_check = new DataInputStream(new FileInputStream(new File(fold.getPath("src", "rec32", "IntegX64boot.dessarre").toString()).getAbsoluteFile()));

                String password_utf = out_check.readUTF();
                if (old.equalsIgnoreCase(password_utf)) {
                    switch (input.trim()) {
                        case "Print[]?":
                            String mov = JOptionPane.showInputDialog(null, "Enter your text");
                            new message(mov);
                            break;
                        case "url.open().desktop":
                            String url = JOptionPane.showInputDialog(null, "Enter your url:");
                            URI url_URI = new URI(url);
                            Desktop desktop_home = Desktop.getDesktop();
                            desktop_home.browse(url_URI);
                            break;

                        case "call_register{b45_90}.function(screenred Event).load==NULL":
                            frame_language.setVisible(false);
                            frame_language.dispose();
                            File call_error = new File(fold.getPath("src", "enum_files", "screen_true").toString()).getAbsoluteFile();
                            call_error.createNewFile();
                            FileWriter write = new FileWriter(call_error);
                            write.write("red_screen:true");
                            write.close();
                            break;

                        case "call_register{br_40_5}?createFile[]":
                            String value = JOptionPane.showInputDialog(null, "System:what will you be write in the file?");
                            String path = JOptionPane.showInputDialog(null, "System:path for file");
                            System.out.println("Path:");
                            file(path, value);
                            JOptionPane.showInputDialog(null, "File is create!");
                            break;
                        case "exit":
                            frame_language.setVisible(false);
                            frame_language.dispose();
                            break;
                        case "reset:IntegX64boot.dessarre[:]?.INPUT=get.read:read1;OUT=read1?.utf=null?.[system.load]":
                            String value_pass = JOptionPane.showInputDialog(null, "Enter a new password:");
                            DataOutputStream value_data = new DataOutputStream(new FileOutputStream(new File(fold.getPath("src", "rec32", "IntegX64boot.dessarre").toString()).getAbsoluteFile()));
                            value_data.writeUTF(value_pass);
                            break;
                        case "reset:g01t.txt[:]?.INPUT=get.read:read2;OUT=read2?.utf=null?.[system.load]":
                            String value_name = JOptionPane.showInputDialog(null, "Enter a new name:");
                            DataOutputStream name_data = new DataOutputStream(new FileOutputStream(new File(fold.getPath("src", "rec32", "g01t.txt").toString()).getAbsoluteFile()));
                           name_data.writeUTF(value_name);
                            break;
                        default:
                            new message("Unable to command:" + input);
                            break;
                    }
                }
            }catch (Exception err){
                try {
                    new message(err.getMessage());
                } catch (Exception ex) {
                 JOptionPane.showMessageDialog(null,ex.getMessage());
                }
            }
        });
    }
    public static void file(String path_string,String name_obj) throws IOException {
        File path = new File(path_string);
        FileWriter write_file = new FileWriter(path);
        write_file.write(String.valueOf(name_obj));
        write_file.close();
        path.createNewFile();
    }

    public static void main(String[] args) {
        new DeGine();
    }
}