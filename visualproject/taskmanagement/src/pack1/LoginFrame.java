package pack1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import pack2.DashboardFrame;

public class LoginFrame extends JFrame {
	private static final long serialVersionUID = 1L;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnRegister;
    private JLabel lblMessage;

    public LoginFrame() {
        // Frame ayarları
        setTitle("Task Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        setResizable(false);
        
        // Ana panel
        JPanel contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 240, 240));
        contentPane.setLayout(null);
        setContentPane(contentPane);
        
        // Başlık
        JLabel lblTitle = new JLabel("TASK MANAGEMENT SYSTEM");
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setBounds(10, 30, 414, 30);
        contentPane.add(lblTitle);
        
        // Kullanıcı adı
        JLabel lblUsername = new JLabel("User Name:");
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
        
        // Butonlar
        btnRegister = new JButton("Sign Up");
        btnRegister.setBounds(160, 180, 90, 30);
        btnRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contentPane.add(btnRegister);
        
        btnLogin = new JButton("Login");
        btnLogin.setBounds(270, 180, 90, 30);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        contentPane.add(btnLogin);
        
        // Mesaj label'ı
        lblMessage = new JLabel("");
        lblMessage.setHorizontalAlignment(SwingConstants.CENTER);
        lblMessage.setForeground(Color.RED);
        lblMessage.setBounds(50, 220, 350, 25);
        contentPane.add(lblMessage);
        
        // Enter tuşu ile giriş yapma
        getRootPane().setDefaultButton(btnLogin);
        
        // Buton olayları
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });
        
        btnRegister.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openRegisterFrame();
            }
        });
    }
    
    private void login() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            lblMessage.setText("Please fill in all fields!");
            return;
        }
        
        User user = UserOperations.login(username, password);
        
        if (user != null) {
            // Giriş başarılı
            DashboardFrame dashboard = new DashboardFrame(user);
            dashboard.setVisible(true);
            this.dispose(); // Login ekranını kapat
        } else {
            lblMessage.setText("Invalid username or password!");
            txtPassword.setText(""); // Şifreyi temizle
        }
    }
    
    private void openRegisterFrame() {
        RegisterFrame registerFrame = new RegisterFrame();
        registerFrame.setVisible(true);
        this.dispose(); // Login ekranını kapat
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    LoginFrame frame = new LoginFrame();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}