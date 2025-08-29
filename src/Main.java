import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Random;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.*;
public class Main extends IOException {
    //file system
    FileSystem fil = FileSystems.getDefault();
    public String password;
    public Point pont1;
    public Point pont3;
    public Point pont7;
    public Point pont8;
    public Point pont9;
    public void run() throws IOException, FontFormatException, InterruptedException {
        //register test
        Thread.sleep(300);
     int reg_agree= JOptionPane.showConfirmDialog(null,"after clicking yes the register test will start...");
     if (reg_agree == JOptionPane.OK_OPTION) {
         System.out.println("reg:");
         for (String str : new kernel().reg1) {
             System.out.println(str);
         }
     } else if (reg_agree == JOptionPane.CANCEL_OPTION) {
         System.exit(0);
     }
        System.out.println("//////");
       //////////////////////////////
      new checking();
        File filescreenfont = (new File(fil.getPath("src", "fonts", "Sho-CardCapsNF.ttf").toString())).getAbsoluteFile();
        Font filefontscreen = Font.createFont(0, filescreenfont).deriveFont(35.0F);
        File filefont1 = (new File(fil.getPath("src", "fonts", "Faithful.ttf").toString())).getAbsoluteFile();
        Font font_program = Font.createFont(0, filefont1).deriveFont(15.0F);
        File filefont2 = (new File(fil.getPath("src", "fonts", "Ubuntu-Title.ttf").toString())).getAbsoluteFile();
        Font font_program2 = Font.createFont(0, filefont1).deriveFont(22.0F);
        ArrayList<File> backgrounds = new ArrayList<>();
        backgrounds.add((new File(fil.getPath("src", "images", "system_background.png").toString())).getAbsoluteFile());
        ArrayList<ImageIcon> imgs = new ArrayList<>();
        imgs.add(new ImageIcon(String.valueOf(backgrounds.get(0))));
        JLabel labelbackground_forframe = new JLabel(imgs.get(0));
        labelbackground_forframe.setVisible(true);
        File checink = (new File(fil.getPath("src", "rec32", "g01t.txt").toString())).getAbsoluteFile();
        File pswrdschk = (new File(fil.getPath("src", "rec32", "IntegX64boot.dessarre").toString())).getAbsoluteFile();
        File icon;
        if (!checink.exists() && !pswrdschk.exists() || !checink.exists() || !pswrdschk.exists() ) {
        screen_red();
        } else {
            icon = (new File(fil.getPath("src", "logo2.1.png").toString())).getAbsoluteFile();
            Start start = new Start();
            JFrame frame = new JFrame("MegaXeno3V");
            frame.setBounds(0, 0, 1920, 1080);
            frame.setUndecorated(true);
            frame.setResizable(false);
            frame.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
            frame.setVisible(false);
            frame.setContentPane(labelbackground_forframe);
            frame.setLayout(null);

           JPanel app_case =new JPanel();
           app_case.setLayout(null);
           app_case.setBorder(BorderFactory.createTitledBorder("auxiliary applications"));
            app_case.setVisible(true);
            app_case.setOpaque(false);
            app_case.setBounds(0,0,600,100);
       frame.getContentPane().add(app_case);
       //programing program
            JPanel panel_programing = new JPanel();
            panel_programing.setVisible(true);
            frame.getContentPane().add(panel_programing);
            panel_programing.setBounds(0,100,180,650);
            panel_programing.setOpaque(false);
            panel_programing.setBorder(BorderFactory.createTitledBorder("programs for programming"));

            JButton IDE=new JButton("I");
            IDE.setVisible(true);
            IDE.setLayout(null);
            IDE.addActionListener(open->{
                new DeGine();
            });
           panel_programing.add(IDE);
            IDE.setBounds(-150,0,200,100);
            start.presspass.addActionListener((event) -> {
                String get;
                File fileInfo = (new File(fil.getPath("src", "rec32", "IntegX64boot.dessarre").toString())).getAbsoluteFile();
                try {
                    DataInputStream buff = new DataInputStream(new FileInputStream(fileInfo));
                  String pass = buff.readUTF();
                   get = start.passwordarea.getText();
                    if (get.equalsIgnoreCase(pass)) {
                        frame.setIconImage((new ImageIcon(String.valueOf(icon))).getImage());
                        new Thread(()->{
                            bootloaderres bit;
                            try {
                                start.framepassword.setVisible(false);
                                    bit = new bootloaderres();

                                bit.startBoot();
                                Thread.sleep(4000);
                                frame.setVisible(true);
                            } catch (Exception e) {
                                error_message(e.getMessage());
                            }
                        }).start();
                    } else {
                            start.passwordarea.setText("");
                     JOptionPane.showMessageDialog(null,"Incorrect password");
                        start.framepassword.setVisible(true);
                    }
                } catch (IOException var9) {
                    System.out.println(var9.getMessage());
                }

            });
            File toolimg = (new File(fil.getPath("src", "sprite", "cursorres-fotor-bg-remover-20250503144549.png").toString())).getAbsoluteFile();
            Toolkit toolkit = Toolkit.getDefaultToolkit();
            Image image = toolkit.getImage(String.valueOf(toolimg));
            Cursor c = toolkit.createCustomCursor(image, new Point(frame.getX(), frame.getY()), "png");
            frame.setCursor(c);
            JButton dispose = new JButton("off system");
            dispose.setBounds(250+700, 0, 120, 50);
            dispose.addActionListener(dis -> {
                System.exit(0);
            });
            dispose.setVisible(true);
            frame.add(dispose);
            dispose.setFont(font_program);
            //Notepad
            File note_icon_pad = new File(fil.getPath("src","images","icon_notepad.png").toString()).getAbsoluteFile();
            JButton Notepad = new JButton("NotePad",new ImageIcon(note_icon_pad.toString()));
            Notepad.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                   pont8 = e.getPoint();
                }
            });
            Notepad.addMouseMotionListener(new MouseMotionAdapter() {
                @Override
                public void mouseDragged(MouseEvent e) {
                   int thisx = Notepad.getLocation().x;
                   int thisy = Notepad.getLocation().y;
                   int x = e.getX() - pont8.x;
                    int y = e.getY() - pont8.y;
                    Notepad.setLocation(x+thisx,y+thisy);
                }
            });
            Notepad.setBounds(0, 50, 120, 50);
            Notepad.setBackground(Color.GRAY);
            Notepad.addActionListener((dis) -> {
                    File notepadFile = new File(fil.getPath("src", "programX64_totalDataRec", "RescandellEditor.exe").toString()).getAbsoluteFile();
                    try {
                        Desktop desk = Desktop.getDesktop();
                        desk.open(notepadFile);
                    } catch (IOException err) {
                        error_message(err.getMessage());
                    }
                });
            Notepad.setVisible(true);
           app_case.add(Notepad);
            Notepad.setFont(font_program);

            //Google
            JButton browser = new JButton("Google");
            browser.setVisible(true);
            app_case.add(browser);
            browser.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                  pont9 = e.getPoint();
                }
            });
            browser.addMouseMotionListener(new MouseMotionAdapter() {
                @Override
                public void mouseDragged(MouseEvent e) {
                    int thisx = browser.getLocation().x;
                    int thisy = browser.getLocation().y;
                    int x = e.getX() - pont9.x;
                    int y = e.getY() - pont9.y;
                    browser.setLocation(thisx + x,thisy+y);
                }
            });
                    browser.addActionListener(g -> {
                        try {
                            URI url = new URI("https://google.com");
                            System.out.println(g.getActionCommand());
                            Desktop google_desktop = Desktop.getDesktop();
                            google_desktop.browse(url);
                        } catch (Exception err) {
                            error_message(err.getMessage());
                        }
                    });
            browser.setBounds(350,10,175,40);
            browser.setBackground(new Color(0x79F100));

            //Explorer
            JButton explorer_button = new JButton("Search...");
            explorer_button.setBackground(new Color(0xFFCC00));
            explorer_button.setVisible(true);
            explorer_button.addActionListener(e ->{
                File search_app = new File(fil.getPath("VirtualStorage","FileManager.exe").toString()).getAbsoluteFile();
                try {
                    Desktop desk = Desktop.getDesktop();
                    desk.open(search_app);
                }catch (Exception ty){
                    error_message(ty.getMessage());
                }
            });
            explorer_button.setLayout(null);
            frame.getContentPane().add(explorer_button);
            explorer_button.setFont(font_program.deriveFont(18f));
            explorer_button.setBounds(1400,75,100,50);
            File calculfile = (new File(fil.getPath("src", "images", "i.png").toString())).getAbsoluteFile();

          final JButton titac = new JButton("Calculator", new ImageIcon(String.valueOf(calculfile)));
            titac.setFont(font_program);
            titac.setBackground(new Color(9, 164, 244, 158));
            titac.setBounds(350, 50, 200, 50);
            titac.addActionListener((bx) -> {
                try {
                    calculatorreally calcul = new calculatorreally();
                    calcul.run();
                }catch (Exception err){
                    error_message(err.getMessage());
                }
                });
            titac.addMouseListener(new MouseAdapter() {
                public void mousePressed(MouseEvent e) {
                    Main.this.pont7 = e.getPoint();
                }
            });
            titac.addMouseMotionListener(new MouseAdapter() {
                public void mouseDragged(MouseEvent e) {
                    int thisx = titac.getLocation().x;
                    int thisy = titac.getLocation().y;
                    int x = e.getX() - Main.this.pont7.getLocation().x;
                    int y = e.getY() - Main.this.pont7.getLocation().y;
                    titac.setLocation(x + thisx, y + thisy);
                }
            });
            titac.setVisible(true);
            app_case.add(titac);
            JLabel namelabel = new JLabel();
            namelabel.setBounds(1300, 745, 1000, 33);
            namelabel.setFont(new Font("Impact", Font.ITALIC, 20));
            namelabel.setForeground(new Color(0xFF00CA));
            namelabel.setVisible(true);
            frame.add(namelabel);
            try {
                File buttnumbr = new File(fil.getPath("src", "rec32", "g01t.txt").toString()).getAbsoluteFile();
              DataInputStream reader2  =new DataInputStream(new FileInputStream(buttnumbr));
                for(String line1 = reader2.readUTF(); line1 != null; line1 = reader2.readUTF()) {
                        namelabel.setText("Name:" + line1);
                    }
                reader2.close();
            } catch (IOException var52) {
                System.out.println(var52.getMessage());
            }
            final JButton nastr = new JButton("Settings");
            nastr.setBackground(Color.BLUE);
                nastr.setFont(new Font("Monospaced", Font.BOLD, 12));
            nastr.addMouseListener(new MouseAdapter() {
                public void mousePressed(MouseEvent e) {
                    Main.this.pont1 = e.getPoint();
                }
            });
            nastr.addMouseMotionListener(new MouseAdapter() {
                public void mouseDragged(MouseEvent e) {
                    int thisx = nastr.getLocation().x;
                    int thisy = nastr.getLocation().y;
                    int x = e.getX() - Main.this.pont1.x;
                    int y = e.getY() - Main.this.pont1.y;
                    nastr.setLocation(x + thisx, y + thisy);
                }
            });
            nastr.addActionListener((clbt0) -> {
                JFrame nstr = new JFrame("Settings");
                nstr.getContentPane().setLayout(null);
                nstr.setBounds(0, 0, 600, 450);
                nstr.getContentPane().setBackground(Color.PINK);
                nstr.setVisible(true);
                JButton backgroundscase = new JButton("Backgrounds");
                backgroundscase.setBounds(0, 50, 250, 50);
                backgroundscase.setVisible(true);
                nstr.getContentPane().add(backgroundscase);
                backgroundscase.setBackground(Color.cyan);
                backgroundscase.setFont(font_program.deriveFont(25.0F));
                backgroundscase.addActionListener((add) -> {
                    JFrame backframe = new JFrame("Settings/Backgrounds");
                    backframe.setResizable(false);
                    backframe.setVisible(true);
                    backframe.setLayout(new FlowLayout());
                    backframe.getContentPane().setBackground(Color.PINK);
                    backframe.setBounds(0, 0, 300, 300);
                    File icon_4back_frm = (new File(fil.getPath("src", "images", "background4_icon.jpg").toString())).getAbsoluteFile();
                    JButton reset4background = new JButton(new ImageIcon(String.valueOf(icon_4back_frm)));
                    reset4background.setBounds(0, 100, 50, 50);
                    reset4background.setBackground(new Color(4566784));
                    reset4background.setLayout(null);
                    reset4background.setVisible(true);
                    backframe.getContentPane().add(reset4background);
                    reset4background.addActionListener((bc) -> {
                        backgrounds.remove(0);
                        backgrounds.add((new File(fil.getPath("src", "images", "background4_frame.jpg").toString())).getAbsoluteFile());
                        imgs.remove(0);
                        imgs.add(new ImageIcon(String.valueOf(backgrounds.get(0))));
                        labelbackground_forframe.setIcon(imgs.get(0));
                        frame.setContentPane(labelbackground_forframe);
                    });
                    File icon_3back_frm = (new File(fil.getPath("src", "images", "background3_icon.png").toString())).getAbsoluteFile();
                    JButton reset3background = new JButton(new ImageIcon(String.valueOf(icon_3back_frm)));
                    reset3background.setBounds(200, 0, 50, 50);
                    reset3background.setBackground(new Color(4566784));
                    reset3background.setLayout(null);
                    reset3background.setVisible(true);
                    backframe.getContentPane().add(reset3background);
                    reset3background.addActionListener((bc) -> {
                        backgrounds.remove(0);
                        backgrounds.add((new File(fil.getPath("src", "images", "background3_frame.png").toString())).getAbsoluteFile());
                        imgs.remove(0);
                        imgs.add(new ImageIcon(String.valueOf(backgrounds.get(0))));
                        labelbackground_forframe.setIcon(imgs.get(0));
                        frame.setContentPane(labelbackground_forframe);
                    });
                    File icon_5back_frm = (new File(fil.getPath("src", "images", "minecraft1_icon.jpg").toString())).getAbsoluteFile();
                    JButton reset5background = new JButton(new ImageIcon(String.valueOf(icon_5back_frm)));
                    reset5background.setBounds(0, 300, 50, 50);
                    reset5background.setBackground(new Color(4566784));
                    reset5background.setLayout(null);
                    reset5background.setVisible(true);
                    backframe.getContentPane().add(reset5background);
                    reset5background.addActionListener((bc) -> {
                        backgrounds.remove(0);
                        backgrounds.add((new File(fil.getPath("src", "images", "minecraft1.jpg").toString())).getAbsoluteFile());
                        imgs.remove(0);
                        imgs.add(new ImageIcon(String.valueOf(backgrounds.get(0))));
                        labelbackground_forframe.setIcon(imgs.get(0));
                        frame.setContentPane(labelbackground_forframe);
                    });

                    File icon_6back_frm = (new File(fil.getPath("src", "images", "minecraft2_icon.jpg").toString())).getAbsoluteFile();
                    JButton reset6background = new JButton(new ImageIcon(String.valueOf(icon_6back_frm)));
                    reset6background.setBounds(100, 300, 50, 50);
                    reset6background.setBackground(new Color(4566784));
                    reset6background.setLayout(null);
                    reset6background.setVisible(true);
                    backframe.getContentPane().add(reset6background);
                    reset6background.addActionListener((bc) -> {
                        backgrounds.remove(0);
                        backgrounds.add((new File(fil.getPath("src", "images", "minecraft2.jpg").toString())).getAbsoluteFile());
                        imgs.remove(0);
                        imgs.add(new ImageIcon(String.valueOf(backgrounds.get(0))));
                        labelbackground_forframe.setIcon(imgs.get(0));
                        frame.setContentPane(labelbackground_forframe);
                    });

                    File icon_7back_frm = (new File(fil.getPath("src", "images", "minecraft3_icon.jpg").toString())).getAbsoluteFile();
                    JButton reset7background = new JButton(new ImageIcon(String.valueOf(icon_7back_frm)));
                    reset7background.setBounds(0, 300, 50, 50);
                    reset7background.setBackground(new Color(4566784));
                    reset7background.setLayout(null);
                    reset7background.setVisible(true);
                    backframe.getContentPane().add(reset7background);
                    reset7background.addActionListener((bc) -> {
                        backgrounds.remove(0);
                        backgrounds.add((new File(fil.getPath("src", "images", "minecraft3.jpg").toString())).getAbsoluteFile());
                        imgs.remove(0);
                        imgs.add(new ImageIcon(String.valueOf(backgrounds.get(0))));
                        labelbackground_forframe.setIcon(imgs.get(0));
                        frame.setContentPane(labelbackground_forframe);
                    });

                    File icon_8back_frm = (new File(fil.getPath("src", "images", "minecraft4_icon.jpg").toString())).getAbsoluteFile();
                    JButton reset8background = new JButton(new ImageIcon(String.valueOf(icon_8back_frm)));
                    reset8background.setBounds(0, 300, 50, 50);
                    reset8background.setBackground(new Color(4566784));
                    reset8background.setLayout(null);
                    reset8background.setVisible(true);
                    backframe.getContentPane().add(reset8background);
                    reset8background.addActionListener((bc) -> {
                        backgrounds.remove(0);
                        backgrounds.add((new File(fil.getPath("src", "images", "minecraft4.jpg").toString())).getAbsoluteFile());
                        imgs.remove(0);
                        imgs.add(new ImageIcon(String.valueOf(backgrounds.get(0))));
                        labelbackground_forframe.setIcon(imgs.get(0));
                        frame.setContentPane(labelbackground_forframe);
                    });

                    File choose_background = (new File(fil.getPath("src", "images", "save_icon.png").toString())).getAbsoluteFile();
                    JButton chose = new JButton(new ImageIcon(String.valueOf(choose_background)));
                   chose.setBounds(0, 550, 15, 15);
chose.setBackground(new Color(0x0CDC65));
                    chose.setLayout(null);
                   chose.setVisible(true);
                    backframe.getContentPane().add(chose);
                 chose.addActionListener((bc) -> {
                     try {
                     JFileChooser file_chooser = new JFileChooser();
                     file_chooser.setDialogTitle("Choose file png or jpg or gif:");
                     file_chooser.setVisible(true);
               file_chooser.showOpenDialog(null);
                         backgrounds.remove(0);
                         imgs.remove(0);
                         backgrounds.add(new File(String.valueOf(file_chooser.getSelectedFile())));
                         imgs.add(new ImageIcon(String.valueOf(backgrounds.get(0))));
                         labelbackground_forframe.setIcon(imgs.get(0));
                         frame.setContentPane(labelbackground_forframe);
                     }catch (Exception err){
                        error_message(err.getMessage());

                     }

                    });


                    File icon_1back_frm = (new File(fil.getPath("src", "images", "background2_icon.png").toString())).getAbsoluteFile();
                    JButton reset1background = new JButton(new ImageIcon(String.valueOf(icon_1back_frm)));
                    reset1background.setBounds(-300, 0, 50, 50);
                    reset1background.setBackground(Color.ORANGE);
                    reset1background.setLayout(null);
                    reset1background.setVisible(true);
                    backframe.getContentPane().add(reset1background);
                    reset1background.addActionListener((bc) -> {
                        backgrounds.remove(0);
                        backgrounds.add((new File(fil.getPath("src", "images", "background2_frame.png").toString())).getAbsoluteFile());
                        imgs.remove(0);
                        imgs.add(new ImageIcon(String.valueOf(backgrounds.get(0))));
                        labelbackground_forframe.setIcon(imgs.get(0));
                        frame.setContentPane(labelbackground_forframe);
                    });
                    File icon_2back_frm = (new File(fil.getPath("src", "images", "bacground1_icon.png").toString())).getAbsoluteFile();
                    JButton reset2background = new JButton(new ImageIcon(String.valueOf(icon_2back_frm)));
                    reset2background.setBounds(100, 0, 50, 50);
                    reset2background.setBackground(Color.cyan);
                    reset2background.setLayout(null);
                    reset2background.setVisible(true);
                    backframe.getContentPane().add(reset2background);
                    reset2background.addActionListener((bc) -> {
                        backgrounds.remove(0);
                        backgrounds.add((new File(fil.getPath("src", "images", "bacground1_frame.png").toString())).getAbsoluteFile());
                        imgs.remove(0);
                        imgs.add(new ImageIcon(String.valueOf(backgrounds.get(0))));
                        labelbackground_forframe.setIcon(imgs.get(0));
                        frame.setContentPane(labelbackground_forframe);
                    });
                    JButton reset10background = new JButton("Return");
                    reset10background.setBounds(0, 550, 100, 50);
                    reset10background.setBackground(Color.cyan);
                    reset10background.setLayout(null);
                    reset10background.setVisible(true);
                    backframe.getContentPane().add(reset10background);
                    reset10background.addActionListener((bc) -> {
                        backgrounds.remove(0);
                        backgrounds.add((new File(fil.getPath("src", "images", "system_background.png").toString())).getAbsoluteFile());
                        imgs.remove(0);
                        imgs.add(new ImageIcon(String.valueOf(backgrounds.get(0))));
                        labelbackground_forframe.setIcon(imgs.get(0));
                        frame.setContentPane(labelbackground_forframe);
                    });
                });
                JButton setbutt = new JButton("info");
                setbutt.setBackground(Color.ORANGE);
                setbutt.setFont(font_program.deriveFont(30.0F));
                setbutt.addActionListener((stnb) -> {
                    JFrame inf = new JFrame("info");
                    inf.setBounds(0, 0, 300, 300);
                    inf.setVisible(true);
                    inf.getContentPane().setBackground(new Color(49, 203, 237));
                    JLabel informationofads = new JLabel("Corporation:System");
                    informationofads.setFont(font_program.deriveFont(20.0F));
                    informationofads.setBounds(0, 0, 500, 50);
                    informationofads.setVisible(true);
                    inf.getContentPane().add(informationofads);
                    JLabel informationofads1 = new JLabel("Founder:Gaster");
                    informationofads1.setFont(font_program.deriveFont(26.0F));
                    informationofads1.setBounds(0, 50, 500, 50);
                    informationofads1.setVisible(true);
                    inf.getContentPane().add(informationofads1);
                    JButton informationofadsbutton = new JButton();
                    informationofadsbutton.setText("My tgk");
                    informationofadsbutton.setFont(font_program.deriveFont(30.0F));
                    informationofadsbutton.setBounds(0, 100, 200, 50);
                    informationofadsbutton.addActionListener((bt) -> {
                        try {
                            Desktop desktop = Desktop.getDesktop();
                            URI url = new URI("https://t.me/rescandellOS");
                            desktop.browse(url);
                        } catch ( URISyntaxException | IOException var3) {
                            throw new RuntimeException(var3);
                        }
                    });
                    informationofadsbutton.setVisible(true);
                    informationofadsbutton.setBackground(new Color(458649));
                    inf.getContentPane().setLayout(null);
                    inf.getContentPane().add(informationofadsbutton);
                    inf.getContentPane().setLayout(null);
                    JButton informationofadsbutton2 = new JButton();
                    informationofadsbutton2.setText("more game");
                    informationofadsbutton2.setFont(font_program.deriveFont(30.0F));
                    informationofadsbutton2.setBounds(0, 150, 200, 50);
                    informationofadsbutton2.addActionListener((bt) -> {
                        try {
                            Desktop desktop2 = Desktop.getDesktop();
                            URI url2 = new URI("http://play.google.com/store/apps/details?id=com.notronium.thecampingadventure");
                            desktop2.browse(url2);
                        } catch (URISyntaxException | IOException var3) {
                            System.out.println(var3.getMessage());
                        }
                    });
                    informationofadsbutton2.setVisible(true);
                    informationofadsbutton2.setBackground(new Color(458649));
                    inf.getContentPane().setLayout(null);
                    inf.getContentPane().add(informationofadsbutton2);
                });
                setbutt.setLayout(null);
                setbutt.setBounds(0, 0, 300, 50);
                setbutt.setVisible(true);
                nstr.add(setbutt);
            });
            nastr.setBounds(700+700, 0, 100, 50);
            nastr.setVisible(true);
            frame.add(nastr);

            File console_icon = new File(fil.getPath("src", "images", "console.jpg").toString());
            JButton console1 = new JButton("SnailBox");
            console1.setBackground(new Color(9, 164, 244, 158));
            console1.addMouseListener(new MouseAdapter() {
                                          public void mousePressed(MouseEvent e) {
                                           pont3 = e.getPoint();
                                          }
                                      });
            console1.addMouseMotionListener(new MouseAdapter() {
                public void mouseDragged(MouseEvent e) {
                    int thisy = console1.getLocation().y;
                    int thisx = console1.getLocation().x;
                    int y = e.getY() - pont3.y;
                    int x = e.getX() - pont3.x;
                    console1.setLocation(thisx + x, thisy + y);
                }
            });
            console1.setBounds(200, 50, 125, 50);
            console1.setFont(font_program);
            console1.setIcon(new ImageIcon(String.valueOf(console_icon)));
            console1.addActionListener((e3) -> {
                Desktop deskopen = Desktop.getDesktop();
                try {
                    deskopen.open((new File(fil.getPath("src", "programX64_totalDataRec", "SnailBox.exe").toString())).getAbsoluteFile());
                } catch (IOException var9) {
                  error_message(var9.getMessage());
                }

            });
            console1.setBackground(Color.CYAN);
            console1.setVisible(true);
           app_case.add(console1);
            JButton buttonenbled = new JButton("off");
            buttonenbled.setBackground(Color.PINK);
            buttonenbled.setFont(font_program);
            buttonenbled.addActionListener((ex) -> {
                try {
                  new kernel().power_shutdown();
                } catch (Exception e) {
                    error_message(e.getMessage());
                }
            });
            buttonenbled.setBounds(550+700, 0, 100, 50);
            buttonenbled.setVisible(true);
            frame.add(buttonenbled);
            JButton restart = new JButton("Restart");
            restart.setBounds(450+700, 0, 100, 50);
            restart.addActionListener((res) -> {
                try {
                    new kernel().power_restart();
                } catch (UnknownHostException e) {
                    error_message(e.getMessage());
                }
            });
            restart.setVisible(true);
            frame.add(restart);
            restart.setFont(font_program);
            JLabel timetxt = new JLabel("data_time");
            timetxt.setVisible(true);
            timetxt.setForeground(new Color(0xF7FF00));
            frame.add(timetxt);
            timetxt.setFont(new Font("Monospaced", Font.BOLD, 25));
            timetxt.setBounds(1300, 800, 400, 33);
            timetxt.setLayout(null);
            new Thread(()->{
                File call_error = new File(fil.getPath("src","enum_files","screen_true").toString()).getAbsoluteFile();
                while (true) {
                    try {
                        Thread.sleep(30);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    if (call_error.exists()) {
                        frame.setVisible(false);
                        frame.dispose();
                        try {
                            screen_red();
                        } catch (Exception err) {
                            try {
                                new message(err.getMessage());
                            } catch (Exception err1) {
                                JOptionPane.showInputDialog(null, err1.getMessage());
                            }
                        }
                    }
                }
            }).start();
            (new Thread(() -> {
                while(true) {
                    Color[] colr = {new Color(0x00D1BB),new Color(0x90BA10),new Color(0xBE2ECA),new Color(0xFF0042),new Color(0xFF8800),new Color(0x38FF00),new Color(0x00A3FF),new Color(0xFF0000),new Color(0x3EC694)};
                    int color = new Random().nextInt(9);
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException var4) {
                        System.out.println(var4.getMessage());
                    }
                    timetxt.setForeground(colr[color]);
                    System.out.println(color);
                    DateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
                    Date date = new Date();
                    String s = dateFormat.format(date);
                    timetxt.setText(s);
                }
            })).start();
        }
    }
    public static void main(String[] args) throws IOException, FontFormatException, InterruptedException {
        Main man = new Main();
        man.run();
    }
    public static void screen_red() throws IOException, FontFormatException {
        File icon;
        FileSystem fil = FileSystems.getDefault();
        File call_error = new File(fil.getPath("src","enum_files","screen_true").toString()).getAbsoluteFile();
        call_error.deleteOnExit();

        File filefont1 = (new File(fil.getPath("src", "fonts", "Faithful.ttf").toString())).getAbsoluteFile();
        Font font_program = Font.createFont(0, filefont1).deriveFont(15f);
        File filescreenfont = (new File(fil.getPath("src", "fonts", "Sho-CardCapsNF.ttf").toString())).getAbsoluteFile();
        Font filefontscreen = Font.createFont(0, filescreenfont).deriveFont(35f);
        JFrame errorscreen2 = new JFrame();
        errorscreen2.setBounds(0, 0, 1920, 1080);
        errorscreen2.setLayout(null);
        errorscreen2.getContentPane().setBackground(Color.RED);
        errorscreen2.getRootPane().setWindowDecorationStyle(0);
        errorscreen2.setUndecorated(true);
        errorscreen2.setResizable(false);
        errorscreen2.setVisible(true);
        errorscreen2.getContentPane().setLayout(null);
        JLabel warningdow = new JLabel("$System$");
        warningdow.setFont(filefontscreen.deriveFont(30.0F));
        warningdow.setBounds(-30, 0, 1000, 1000);
        warningdow.setVisible(true);
        errorscreen2.add(warningdow);
        icon = new File(fil.getPath("src", "images", "dead_smile.png").toString()).getAbsoluteFile();
        JLabel smile = new JLabel(new ImageIcon(String.valueOf(icon)));
        smile.setBounds(-400, -400, 1000, 1000);
        smile.setVisible(true);
        errorscreen2.add(smile);
        JLabel warningdow3 = new JLabel("we did not find the necessary files for the system in the RES32 folder");
        warningdow3.setFont(font_program.deriveFont(25F));
        warningdow3.setBounds(0, 0, 1000, 1000);
        warningdow3.setVisible(true);
        errorscreen2.add(warningdow3);
        JLabel warningdow4 = new JLabel("<html>contact the creator or <br>reinstall the b45_90 register.<br>Email:wisanimation7@gmail.com</html>");
        warningdow4.setFont(font_program.deriveFont(16.0F));
        warningdow4.setBounds(0, 200, 1000, 1000);
        warningdow4.setVisible(true);
        errorscreen2.add(warningdow4);
        new Thread(() -> {
            while(true) {
                try {
                    Thread.sleep(15);
                    warningdow.setLocation(warningdow.getX() + 1, warningdow.getY());
                } catch (InterruptedException var2) {
                    JOptionPane.showMessageDialog(null,"Something is wrong");
                }
            }
        }).start();
        try {
            File sonderror = (new File(fil.getPath("src", "rec32", "reos32", "detailsounds", "detalErrorscreen.wav").toString())).getAbsoluteFile();
            AudioInputStream pusk = AudioSystem.getAudioInputStream(sonderror);
            Clip clvoid = AudioSystem.getClip();
            clvoid.open(pusk);
            clvoid.start();
            clvoid.loop(100);
            System.out.println("error");

            try {
                Thread.sleep(clvoid.getMicrosecondLength() / 1000L + 20000L);
            } catch (InterruptedException var49) {
                System.out.println(var49.getMessage());
                System.exit(0);
            }

            clvoid.close();
            errorscreen2.setVisible(false);
        } catch (IOException | LineUnavailableException | UnsupportedAudioFileException var50) {
            System.out.println(var50.getMessage());
        }

        try {
            Thread.sleep(2500L);
        } catch (InterruptedException var48) {
            System.out.println(var48.getMessage());
        }

        errorscreen2.setVisible(false);
        JOptionPane.showMessageDialog(null, "Welcome to RescandellOS!");
        String treat = JOptionPane.showInputDialog(null, "how to treat you?(maximum 7 letters)");
        if (treat.length() < 7 | treat.length() == 7) {
            try {
                DataOutputStream trt = new DataOutputStream((new FileOutputStream(new File(fil.getPath("src", "rec32", "g01t.txt").toString()).getAbsoluteFile())));
                trt.writeUTF(treat);
            } catch (IOException var47) {
                System.out.println(var47.getMessage());
                System.exit(0);
            }

            if (!treat.isEmpty()) {
                String pass = (new Main()).password = JOptionPane.showInputDialog(null, "Please " + treat + " enter your new password");
                if (!pass.isEmpty()) {
                    DataOutputStream trt = new DataOutputStream((new FileOutputStream(new File(fil.getPath("src", "rec32", "IntegX64boot.dessarre").toString()).getAbsoluteFile())));
                    trt.writeUTF(pass);
                    JOptionPane.showMessageDialog(null, "System is upload!");
                  System.exit(0);
                }
            } else {
                JOptionPane.showMessageDialog(null, "please enter your password!");
                JOptionPane.showMessageDialog(null, "please restarting your system");
                System.exit(0);
            }
        } else {
            JOptionPane.showMessageDialog(null, "your name length does not meet system requirements");
            System.exit(0);
        }
    }
    public static String error_message(String error_message){
        JLabel labelmess = new JLabel("<html><br>" + error_message + "</html>");
        labelmess.setBounds(20, 0, 400, 100);
        JButton button1 = new JButton("Ok");
        button1.setBounds(350 / 2 - 70, 75, 50, 30);
        button1.setLayout(null);

        button1.setBackground(Color.blue);

        JButton close = new JButton("X");
        close.setForeground(new Color(0xFF0000));
        close.setBounds(350, 0, 50, 30);
        close.setFont(new Font("Italic",Font.BOLD,16));
        close.setLayout(null);
        close.setBackground(new Color(0x9C0093));

        labelmess.setForeground(Color.CYAN);
        JFrame frameDes = new JFrame();
        frameDes.setLayout(null);
        frameDes.getContentPane().setBackground(Color.PINK);
        frameDes.setUndecorated(true);
        frameDes.setResizable(false);
        frameDes.setVisible(true);
        frameDes.getContentPane().add(labelmess);
        frameDes.getContentPane().add(button1);
        frameDes.getContentPane().add(close);
        frameDes.setBounds(0, 0, 400, 115);

        //Action
        close.addActionListener(cls -> {
            frameDes.setVisible(false);
        });

        button1.addActionListener(mes -> {
            frameDes.setVisible(false);
        });
        return error_message;
    }
    }