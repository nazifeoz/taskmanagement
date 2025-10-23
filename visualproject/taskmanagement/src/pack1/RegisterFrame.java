package pack1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegisterFrame extends JFrame {
	 private static final long serialVersionUID = 1L;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmPassword;
    private JButton btnRegister;
    private JButton btnBack;
    private JLabel lblMessage;

    public RegisterFrame() {
        // Frame ayarları
        setTitle("Task Management System - Register");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 350);
        setResizable(false);
        
        // Ana panel
        JPanel contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 240, 240));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        
        // Başlık
        JLabel lblTitle = new JLabel("USER REGISTRATION");
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setBounds(10, 30, 414, 30);
        contentPane.add(lblTitle);
        
        // Kullanıcı adı
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        lblUsername.setBounds(50, 90, 100, 25);
        contentPane.add(lblUsername);
        
        txtUsername = new JTextField();
        txtUsername.setBounds(160, 90, 200, 25);
        contentPane.add(txtUsername);
        
        // Şifre
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        lblPassword.setBounds(50, 130, 100, 25);
        contentPane.add(lblPassword);
        
        txtPassword = new JPasswordField();
        txtPassword.setBounds(160, 130, 200, 25);
        contentPane.add(txtPassword);
        
        // Şifre tekrar
        JLabel lblConfirmPassword = new JLabel("Confirm Pass:");
        lblConfirmPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        lblConfirmPassword.setBounds(50, 170, 100, 25);
        contentPane.add(lblConfirmPassword);
        
        txtConfirmPassword = new JPasswordField();
        txtConfirmPassword.setBounds(160, 170, 200, 25);
        contentPane.add(txtConfirmPassword);
        
        // Şifre kuralları
        JLabel lblPasswordRules = new JLabel("<html>Password must contain:<br/>- At least 8 characters<br/>- At least 1 uppercase letter<br/>- At least 1 number</html>");
        lblPasswordRules.setFont(new Font("Arial", Font.ITALIC, 12));
        lblPasswordRules.setBounds(160, 200, 200, 60);
        contentPane.add(lblPasswordRules);
        
        // Butonlar
        btnRegister = new JButton("Register");
        btnRegister.setBounds(160, 270, 90, 30);
        btnRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contentPane.add(btnRegister);
        
        btnBack = new JButton("Back");
        btnBack.setBounds(270, 270, 90, 30);
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contentPane.add(btnBack);
        
        // Mesaj label'ı
        lblMessage = new JLabel("");
        lblMessage.setHorizontalAlignment(SwingConstants.CENTER);
        lblMessage.setForeground(Color.RED);
        lblMessage.setBounds(50, 310, 350, 25);
        contentPane.add(lblMessage);
        
        // Buton olayları
        btnRegister.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                register();
            }
        });
        
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openLoginFrame();
            }
        });
    }
    
    private void register() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        String confirmPassword = new String(txtConfirmPassword.getPassword());
        
        // Boş alan kontrolü
        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            lblMessage.setText("Please fill in all fields!");
            return;
        }
        
        // Şifre eşleşme kontrolü
        if (!password.equals(confirmPassword)) {
            lblMessage.setText("Passwords do not match!");
            txtPassword.setText("");
            txtConfirmPassword.setText("");
            return;
        }
        
        // Şifre kuralları kontrolü
        if (!PasswordValidator.isValidPassword(password)) {
            lblMessage.setText(PasswordValidator.getPasswordErrorMessage(password));
            txtPassword.setText("");
            txtConfirmPassword.setText("");
            return;
        }
        
        // Kullanıcı adı kontrolü
        if (UserOperations.isUsernameExists(username)) {
            lblMessage.setText("Username already exists!");
            return;
        }
        
        // Şifre unique kontrolü
        if (UserOperations.isPasswordExists(password)) {
            lblMessage.setText("This password is already in use!");
            txtPassword.setText("");
            txtConfirmPassword.setText("");
            return;
        }
        
        // Kayıt işlemi
        if (UserOperations.register(username, password)) {
            JOptionPane.showMessageDialog(this, 
                "Registration successful! Please login.", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            openLoginFrame();
        } else {
            lblMessage.setText("Registration failed! Please try again.");
        }
    }
    
    private void openLoginFrame() {
        LoginFrame loginFrame = new LoginFrame();
        loginFrame.setVisible(true);
        this.dispose();
    }
}