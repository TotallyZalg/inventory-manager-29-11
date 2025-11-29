package minithesis;

import java.awt.*;
import javax.swing.*;

public class OpenWindow {

    String companyName = "STI";

    JFrame window = new JFrame("Inventory Manager");
    JLabel welcome = new JLabel("<html>You're trying to access: <br>" 
        + companyName + "'s Inventory Manager"
        + "<br><br> Enter login credentials:</html>");

    JTextField inputCredentialsU = new JTextField();
    JPasswordField inputCredentialsPASS = new JPasswordField();
    JButton loginBtn = new JButton("Login");

    String fileUsername;
    String filePassword;

    public OpenWindow() {

        loadCredentials();

        window.setSize(360, 680);
        window.setLayout(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLocationRelativeTo(null);
        window.getContentPane().setBackground(new Color(50, 50, 50));

        // Add custom logo - replace "mylogo.png" with your file name if different
        ImageIcon rawLogo = new ImageIcon(getClass().getResource("/minithesis/mylogo.png"));
        Image scaledLogo = rawLogo.getImage().getScaledInstance(80, 50, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(scaledLogo));
        logoLabel.setBounds(10, 10, 80, 50);
        window.add(logoLabel);

        welcome.setBounds(75, 70, 300, 150);
        welcome.setFont(new Font("SansSerif", Font.PLAIN, 18));
        welcome.setForeground(Color.WHITE);

        inputCredentialsU.setBounds(20, 240, 300, 50);
        inputCredentialsU.setFont(new Font("SansSerif", Font.PLAIN, 16));
        inputCredentialsU.setBackground(new Color(70, 70, 70));
        inputCredentialsU.setForeground(Color.WHITE);
        inputCredentialsU.setCaretColor(Color.WHITE);

        inputCredentialsPASS.setBounds(20, 300, 300, 50);
        inputCredentialsPASS.setFont(new Font("SansSerif", Font.PLAIN, 16));
        inputCredentialsPASS.setBackground(new Color(70, 70, 70));
        inputCredentialsPASS.setForeground(Color.WHITE);
        inputCredentialsPASS.setCaretColor(Color.WHITE);

        loginBtn.setBounds(20, 360, 300, 50);
        loginBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        loginBtn.setBackground(new Color(70, 70, 70));
        loginBtn.setForeground(Color.WHITE);

        window.add(welcome);
        window.add(inputCredentialsU);
        window.add(inputCredentialsPASS);
        window.add(loginBtn);

        loginBtn.addActionListener(e -> checkCredentials());

        window.setVisible(true);
    }

    private void loadCredentials() {
        // Assuming credentials.txt is loaded as before
        fileUsername = "root";
        filePassword = "root";
    }

    private void checkCredentials() {
        String user = inputCredentialsU.getText().trim();
        String pass = new String(inputCredentialsPASS.getPassword()).trim();

        if (user.equals(fileUsername) && pass.equals(filePassword)) {
            window.dispose();
            new InventoryPage();
        } else {
            JOptionPane.showMessageDialog(null, "Incorrect login credentials.");
        }
    }
}