package login;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Login {

    private JFrame frmLogin;
    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Login window = new Login();
                    window.frmLogin.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Login() {
        initialize();
    }

    private void initialize() {
        frmLogin = new JFrame();
        frmLogin.setTitle("LOGIN");
        frmLogin.setBounds(100, 100, 379, 400);
        frmLogin.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmLogin.setLocationRelativeTo(null);
        frmLogin.getContentPane().setLayout(null);

        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Tahoma", Font.BOLD, 20));
        txtUsername.setBounds(52, 86, 258, 37);
        frmLogin.getContentPane().add(txtUsername);
        txtUsername.setColumns(10);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblUsername.setBounds(56, 59, 105, 19);
        frmLogin.getContentPane().add(lblUsername);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblPassword.setBounds(52, 136, 105, 19);
        frmLogin.getContentPane().add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Tahoma", Font.BOLD, 20));
        txtPassword.setBounds(52, 166, 258, 37);
        frmLogin.getContentPane().add(txtPassword);

        JButton btnIniciar = new JButton("Iniciar Sesión");
        btnIniciar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Connection cx = DriverManager.getConnection("jdbc:mysql://localhost/grupo304", "root", "");
                    PreparedStatement ps = null;
                    ps = cx.prepareStatement("SELECT * FROM usuario WHERE username=? AND password=?");
                    ps.setString(1, txtUsername.getText());
                    ps.setString(2, txtPassword.getText());
                    ResultSet rs = ps.executeQuery();
                    System.out.println(ps.toString());
                    
                    if(rs.next()) {
                        JOptionPane.showMessageDialog(null, "datos correctos");
                    } else {
                        JOptionPane.showMessageDialog(null, "usuario y /o contraseña incorrecta");
                    }
                    
                } catch (SQLException e1) {
                    e1.printStackTrace();
                    JOptionPane.showMessageDialog(null, "usuario y /o contraseña incorrecta");
                }
            }
        });
        
        btnIniciar.setFont(new Font("Tahoma", Font.BOLD, 20));
        btnIniciar.setBounds(52, 246, 258, 50);
        frmLogin.getContentPane().add(btnIniciar);
    }
}
