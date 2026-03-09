//FINAL CODE
package ui;
import db.DBConnection;
import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {
    //Variables Used
    JLabel lblUser, lblPass, lblRoll, lblTitle, lblSub;//for text
    JTextField txtUser, txtRoll;//username & roll no input
    JPasswordField txtPass; // password secure input
    JButton btnLogin;   //login action trigger

    public LoginFrame() {

        UIManager.put("Label.font", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 14));
        UIManager.put("OptionPane.font", new Font("Segoe UI", Font.PLAIN, 14));

        setTitle("Online Exam System");
        setSize(420, 320);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        lblTitle = new JLabel("Student Login");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setBounds(135, 20, 200, 30);
        add(lblTitle);

        lblSub = new JLabel("Login to start your examination");
        lblSub.setBounds(105, 55, 250, 20);
        add(lblSub);

        lblUser = new JLabel("Username");
        lblUser.setBounds(70, 95, 100, 25);
        add(lblUser);

        txtUser = new JTextField();
        txtUser.setBounds(180, 95, 170, 30);
        add(txtUser);

        lblPass = new JLabel("Password");
        lblPass.setBounds(70, 135, 100, 25);
        add(lblPass);

        txtPass = new JPasswordField();
        txtPass.setBounds(180, 135, 170, 30);
        add(txtPass);

        lblRoll = new JLabel("Roll No");
        lblRoll.setBounds(70, 175, 100, 25);
        add(lblRoll);

        txtRoll = new JTextField();
        txtRoll.setBounds(180, 175, 170, 30);
        add(txtRoll);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(150, 225, 120, 35);
        btnLogin.setBackground(new Color(0, 120, 215));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        add(btnLogin);
        //Call to login method
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });


        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void login() {
            //connecting the backend using JDBC mysql connection
        try {
            Connection con = DBConnection.getConnection();
            //why id? because of results to showcase on the screen to user
            String sql = "SELECT student_id, name FROM student WHERE username=? AND password=? AND rollno=?";
            //for our understanding
            //PreparedStatement JDBC ka ek interface hai jo SQL query ko pehle compile 
            //karta hai aur baad mein safely execute karta hai.
            PreparedStatement ps = con.prepareStatement(sql);
            //GUI input ko SQL query ke saath bind kiya
            ps.setString(1, txtUser.getText());
            ps.setString(2, new String(txtPass.getPassword()));
            ps.setString(3, txtRoll.getText());

            ResultSet rs = ps.executeQuery();
            //Authentication Check
            if (rs.next()) {
                int studentId = rs.getInt("student_id");
                String name = rs.getString("name");
                 //Message Box
                JOptionPane.showMessageDialog(this,
                        "Welcome " + name + "\nStudent ID: " + studentId);
             
                new SubjectFrame(studentId);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login Details");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new LoginFrame();
    }
}
