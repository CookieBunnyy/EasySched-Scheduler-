package Packs;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.border.EmptyBorder;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.SoftBevelBorder;

class HomeFrame {
    private JFrame frame;

    public HomeFrame() {
        frame = new JFrame("Welcome to Your Personal Scheduler!");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.getContentPane().setLayout(new BorderLayout());
        frame.setLocationRelativeTo(null); 

       
        frame.getContentPane().setBackground(new Color(109, 129, 150)); 

      
        JPanel solidColorPanel = new JPanel();
        solidColorPanel.setBackground(new Color(183, 205, 215)); 
        solidColorPanel.setLayout(new BorderLayout());
        frame.getContentPane().add(solidColorPanel, BorderLayout.CENTER);

        
        JLabel iconLabel = new JLabel();
        iconLabel.setBackground(new Color(104, 168, 165));
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        try {
          
            ImageIcon originalIcon = new ImageIcon("D:\\Cat with Clock Cartoon Logo (5).png"); 

            
            int iconWidth = 450; 
            int iconHeight = 450; 
            Image highQualityIcon = originalIcon.getImage()
                .getScaledInstance(iconWidth, iconHeight, Image.SCALE_SMOOTH);

            iconLabel.setIcon(new ImageIcon(highQualityIcon));
        } catch (Exception e) {
            System.err.println("Icon could not be loaded: " + e.getMessage());
        }
        solidColorPanel.add(iconLabel, BorderLayout.NORTH);

    
        String name = showCustomInputDialog();

        JLabel welcomeLabel = new JLabel("Welcome, " + name + " to your Personal Scheduler!!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Agency FB", Font.BOLD, 21));
        welcomeLabel.setForeground(new Color(255, 255, 255)); 
        welcomeLabel.setOpaque(false);
        solidColorPanel.add(welcomeLabel, BorderLayout.CENTER);

        
        Timer fadeInTimer = new Timer(70, new ActionListener() {
            float opacity = 0.0f;

            @Override
            public void actionPerformed(ActionEvent e) {
                opacity += 0.05f;
                if (opacity >= 1.0f) {
                    opacity = 1.0f;
                    ((Timer) e.getSource()).stop();
                }
                welcomeLabel.setForeground(new Color(84, 99, 115, Math.round(opacity * 255)));
                
            }
        });
        fadeInTimer.start();

        // Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setForeground(new Color(255, 255, 255));
        buttonPanel.setBorder(new SoftBevelBorder(BevelBorder.LOWERED, new Color(157, 189, 191), new Color(173, 200, 201), new Color(173, 200, 201), new Color(173, 200, 201)));
        buttonPanel.setBackground(new Color(101, 156, 163)); 
        buttonPanel.setLayout(new FlowLayout());
        
        // Proceed Button
        JButton proceedButton = new JButton("Proceed") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20); // Rounded corners
                super.paintComponent(g);
            }

            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getForeground());
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20); // Rounded corners
            }
        };
        proceedButton.setOpaque(false);
        proceedButton.setContentAreaFilled(false);
        proceedButton.setBackground(new Color(169, 197, 214));
        proceedButton.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
        proceedButton.setForeground(new Color(0, 166, 83));
        proceedButton.setFocusPainted(false);
        proceedButton.addActionListener(e -> {
            frame.dispose(); 
            SwingUtilities.invokeLater(() -> new EasySchedMain());
            try {
                Clip clip = AudioSystem.getClip();
                clip.open(AudioSystem.getAudioInputStream(new File("C:\\Windows\\Media\\Windows Print complete.wav")));
                clip.start(); 
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            
        });

        JButton exitButton = new JButton("Exit") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                super.paintComponent(g);
                
            }
           

            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getForeground());
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
            }
        };
        exitButton.setOpaque(false);
        exitButton.setContentAreaFilled(false);
        exitButton.setBackground(new Color(169, 197, 214));
        exitButton.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
        exitButton.setForeground(new Color(255, 85, 85));
        exitButton.setFocusPainted(false);
        exitButton.addActionListener(e -> System.exit(0));
        

        // Add buttons to the panel
        buttonPanel.add(proceedButton);
        buttonPanel.add(exitButton);
        solidColorPanel.add(buttonPanel, BorderLayout.SOUTH);

        
        // Show the frame
        frame.setVisible(true);
        try {
            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(new File("C:\\Windows\\Media\\Ring06.wav")));
            clip.start(); 
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    

    private String showCustomInputDialog() {
        
        JPanel panel = new JPanel();
        panel.setBackground(new Color(230, 241, 242)); 

        JLabel label = new JLabel("Enter your name:");
        label.setFont(new Font("Agency FB", Font.BOLD, 16));
        label.setForeground(new Color(70, 64, 69)); 
        label.setHorizontalAlignment(SwingConstants.CENTER);

        JTextField textField = new JTextField(20);
        textField.setFont(new Font("Agency FB", Font.PLAIN, 16));
        textField.setForeground(new Color(70, 64, 69)); 
        textField.setBackground(new Color(255, 255, 255));
        textField.setPreferredSize(new Dimension(250, 30));

        panel.setLayout(new BorderLayout());
        panel.add(label, BorderLayout.NORTH);
        panel.add(textField, BorderLayout.CENTER);

       
        String name = "";
        while (name.trim().isEmpty()) {
            int option = JOptionPane.showOptionDialog(frame, panel, "Personal Scheduler",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                    null, new Object[] { "OK" }, "OK");

            if (option == JOptionPane.OK_OPTION) {
                name = textField.getText();
               
                if (name.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Name is required. Please enter a valid name.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                break; 
            }
        }

        return name.trim();
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HomeFrame());
    }
}
