import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.io.*;
import java.net.InetAddress;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;

public class Start {
    JFrame framepassword;
    JButton presspass;
    JPasswordField passwordarea;
    public Start() throws IOException, FontFormatException, InterruptedException {
        FileSystem fil = FileSystems.getDefault();
        File start_bat_file = new File(fil.getPath("src","bat_files","BAT_START_RESTOR.bat").toString()).getAbsoluteFile();
       Desktop bat_start = Desktop.getDesktop();
       bat_start.open(start_bat_file);

        File font = new File(fil.getPath("src","fonts","Sho-CardCapsNF.ttf").toString()).getAbsoluteFile();
        Font font_font = Font.createFont(Font.TRUETYPE_FONT,font).deriveFont(30f);
    //background
    File background = new File(fil.getPath("src", "images", "Background.jpg").toString()).getAbsoluteFile();
    ImageIcon image = new ImageIcon(String.valueOf(background));
    JLabel BackgroundLabel = new JLabel(image);
    BackgroundLabel.setVisible(true);
    //fonts
    Font passwordfont = null;
    try {
        passwordfont = Font.createFont(Font.TRUETYPE_FONT, new File(fil.getPath("src", "fonts", "Faithful.ttf").toString()).getAbsoluteFile()).deriveFont(20f);
    } catch (FontFormatException e) {
        throw new RuntimeException(e);
    } catch (IOException e) {
        throw new RuntimeException(e);
    }


    //password
    framepassword = new JFrame();
    framepassword.setBounds(0, 0, 1920, 1080);
    framepassword.setLayout(null);
    framepassword.setContentPane(BackgroundLabel);
    framepassword.setUndecorated(true);
    framepassword.setResizable(false);
    framepassword.setVisible(true);

    passwordarea = new JPasswordField();
    passwordarea.setBackground(new Color(0x00AE65));

    passwordarea.setSelectedTextColor(Color.RED
    );
    passwordarea.setSelectedTextColor(Color.blue);
    passwordarea.setVisible(true);
    passwordarea.setFont(passwordfont);
    passwordarea.setLayout(null);
    framepassword.getContentPane().add(passwordarea);


    presspass = new JButton("Launch");


    presspass.setFont(passwordfont);
    presspass.setVisible(true);
    framepassword.getContentPane().add(presspass);
    presspass.setBackground(Color.BLUE);
    //buffread
    File read_file = new File(fil.getPath("src", "rec32", "g01t.txt").toString()).getAbsoluteFile();
    BufferedReader buff = null;
    try {
        buff = new BufferedReader(new FileReader(read_file));
    } catch (FileNotFoundException e) {
        throw new RuntimeException(e);
    }
    String buff_string = null;
    try {
        buff_string = buff.readLine();
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
    //icon
    File icon_user = new File(fil.getPath("src", "images", "icon_user.jpg").toString()).getAbsoluteFile();
    JLabel icon_user_label = new JLabel(new ImageIcon(String.valueOf(icon_user)));
    icon_user_label.setVisible(true);
    icon_user_label.setText(buff_string);
    icon_user_label.setForeground(new Color(0x9F0BF4));
    icon_user_label.setLayout(null);
    icon_user_label.setFont(font_font.deriveFont(22f));
    framepassword.getContentPane().add(icon_user_label);
    icon_user_label.setBounds(300, 500, 700, 55);
    new Thread(() -> {
        try {
            Thread.sleep(10);
            passwordarea.setBounds(1920 / 3, 600, 400, 60);
            presspass.setBounds(1920 / 3 + 150, 700, 100, 35);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }).start();
}


    public static void main(String[] args) throws IOException, FontFormatException, InterruptedException {
        Start strt = new Start();
    }
}