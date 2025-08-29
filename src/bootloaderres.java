import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;

public class bootloaderres extends JFrame {
    private JProgressBar progressBar;
    private JLabel textLabel;
    private Timer timer;
    private int progress = 0;
    private float textAlpha = 0f; // Прозрачность текста для анимации

    public bootloaderres() throws IOException, FontFormatException, InterruptedException {
        FileSystem flnboot = FileSystems.getDefault();

        File codes7;
        try {
            codes7 = (new File(flnboot.getPath("src", "music", "startup.wav").toString())).getAbsoluteFile();
            AudioInputStream start = AudioSystem.getAudioInputStream(codes7);
            Clip startclip = AudioSystem.getClip();
            startclip.open(start);
            startclip.start();
            System.out.println("music listen");
            new Thread(() -> {
                try {
                    Thread.sleep(startclip.getMicrosecondLength() / 1000L);
                    startclip.close();
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
            }).start();

        } catch (IOException | LineUnavailableException | UnsupportedAudioFileException var51) {
            System.out.println(var51.getMessage());
        }

        setTitle("Rescandell Bootloader");
        setSize(800, 360);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(true);
        //src/images/Rescandellicon.jpg
        setIconImage(new ImageIcon(String.valueOf(new File(flnboot.getPath("src", "images", "Rescandellicon.jpg").toString()).getAbsoluteFile())).getImage());

        // Установка красивого фона
        setContentPane(new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                // Градиентный фон

                GradientPaint gradient1 = new GradientPaint(0, 0, new Color(99, 218, 17, 255), getWidth(), getHeight(), new Color(241, 16, 144, 199));

                g2d.setPaint(gradient1);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        });
//C:\Users\admin\Desktop\Rescandell2.1\src\fonts\Sho-CardCapsNF.ttf
        Font customFont = Font.createFont(Font.TRUETYPE_FONT, new File(String.valueOf(flnboot.getPath("src", "fonts", "Sho-CardCapsNF.ttf"))));
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        // Регистрация шрифта
        ge.registerFont(customFont);

        Font myFont = customFont.deriveFont(70f);
        textLabel = new JLabel("MegaXeno 3V™");
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setFont(myFont);

        textLabel.setForeground(new Color(255, 255, 255, (int) (textAlpha * 500))); // Начальная прозрачность

        // Прогресс-бар с улучшенным стилем
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setForeground(new Color(0, 255, 128)); // Яркий зеленый цвет
        progressBar.setBackground(new Color(30, 30, 30)); // Темный фон
        progressBar.setBorder(BorderFactory.createLineBorder(new Color(50, 50, 50), 2));
        progressBar.setString("Wait for kernel...");
        //load for kernel
        new Thread(() -> {
            try {
                Thread.sleep(1000);
                progressBar.setString("Upload kernel");
                Thread.sleep(1000);
                progressBar.setString("starting");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).start();

        // Панель для размещения элементов
        JPanel panel = new JPanel();
        panel.setOpaque(false); // Прозрачная панель
        panel.setLayout(new BorderLayout());
        panel.add(textLabel, BorderLayout.CENTER);
        panel.add(progressBar, BorderLayout.SOUTH);

        add(panel);

        // Таймер для анимации загрузки и текста
        timer = new Timer(30, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                progress++;
                progressBar.setValue(progress);

                // Анимация появления текста
                if (textAlpha < 1.0f) {
                    textAlpha += 0.02f; // Плавное появление текста
                    if (textAlpha > 1.0f) {
                        textAlpha = 1.0f; // Ограничиваем значение alpha
                    }
                    textLabel.setForeground(new Color(255, 255, 255, (int) (textAlpha * 255)));
                }

                // Завершение загрузки
                if (progress >= 100) {
                    timer.stop();
                    dispose();
                }
            }
        });
    }

    public void startBoot() {
        timer.start();
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    bootloaderres bootLoader = new bootloaderres();
                    bootLoader.startBoot();
                } catch (Exception err) {
                    JOptionPane.showMessageDialog(null, "Error:" + err.getMessage());
                }
            }
        });
    }
}