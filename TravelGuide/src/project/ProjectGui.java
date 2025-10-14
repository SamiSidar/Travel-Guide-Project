package project;

import java.awt.EventQueue;
import javax.swing.*;

public class ProjectGui {

    private JFrame frame;
    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                ProjectGui window = new ProjectGui();
                window.frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public ProjectGui() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame("Login");
        frame.setBounds(500, 500, 400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JLabel lblUsername = new JLabel("Kullanıcı Adı:");
        lblUsername.setBounds(50, 50, 100, 25);
        frame.getContentPane().add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(150, 50, 150, 25);
        frame.getContentPane().add(txtUsername);
        txtUsername.setColumns(10);

        JLabel lblPassword = new JLabel("Şifre:");
        lblPassword.setBounds(50, 90, 100, 25);
        frame.getContentPane().add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(150, 90, 150, 25);
        frame.getContentPane().add(txtPassword);

        JButton btnLogin = new JButton("Giriş");
        btnLogin.setBounds(150, 130, 100, 30);
        frame.getContentPane().add(btnLogin);

        btnLogin.addActionListener(e -> {
            String username = txtUsername.getText();
            String password = new String(txtPassword.getPassword());

            // Basit giriş kontrolü
            if (username.equals("admin") && password.equals("admin123")) {
                JOptionPane.showMessageDialog(frame, "Admin girişi başarılı!");
                new AdminPanel(); // Admin arayüzünü aç
                frame.dispose();
            } else if (username.equals("user") && password.equals("user123")) {
                JOptionPane.showMessageDialog(frame, "Kullanıcı girişi başarılı!");
                new UserPanel(); // Kullanıcı arayüzünü aç
                frame.dispose();
            } else {
                JOptionPane.showMessageDialog(frame, "Hatalı kullanıcı adı veya şifre!");
            }
        });
    }
}
