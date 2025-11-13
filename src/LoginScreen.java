import javax.swing.*;

public class LoginScreen extends JFrame {
    JTextField userField;
    JPasswordField passField;

    public LoginScreen() {
        setTitle("Admin Login");
        setSize(300, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new java.awt.GridLayout(3, 2));

        add(new JLabel("Username:"));
        userField = new JTextField();
        add(userField);

        add(new JLabel("Password:"));
        passField = new JPasswordField();
        add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.addActionListener(e -> login());
        add(loginBtn);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void login() {
        String user = userField.getText();
        String pass = new String(passField.getPassword());
        if (user.equals("admin") && pass.equals("admin")) {
            dispose();
            new Dashboard();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials");
        }
    }
}
