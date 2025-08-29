import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;

public class message {
    public message(String text) throws IOException, FontFormatException {
        FileSystem files = FileSystems.getDefault();
        File filescreenfont = new File(files.getPath("src", "fonts", "Sho-CardCapsNF.ttf").toString()).getAbsoluteFile();
        Font filefontscreen = Font.createFont(Font.TRUETYPE_FONT, filescreenfont).deriveFont(35f);

        JLabel labelmess = new JLabel(text);
        labelmess.setBounds(20,0,700,20);
        JButton button1 = new JButton("Ok");
        button1.setBounds(350/2-70,75,50,30);
        button1.setLayout(null);
        button1.setBackground(Color.blue);

        JButton close = new JButton("X");
        close.setForeground(new Color(0xFF0000));
        close.setBounds(350,0,50,30);
        close.setFont(filefontscreen.deriveFont(16f));
        close.setLayout(null);
        close.setBackground(new Color(0x9C0093));


        labelmess.setForeground(Color.CYAN);
        JFrame frameDes = new JFrame();
        frameDes.setBounds(0,0,400,115);
        frameDes.setLayout(null);
        frameDes.getContentPane().setBackground(Color.PINK);
        frameDes.setUndecorated(true);
        frameDes.setResizable(false);

        frameDes.setVisible(true);
        frameDes.getContentPane().add(labelmess);
        frameDes.getContentPane().add(button1);
        frameDes.getContentPane().add(close);

        //Action
        close.addActionListener(cls ->{
            frameDes.setVisible(false);
        });

        button1.addActionListener(mes ->{
            //
        });
    }

}
