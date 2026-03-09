package javaapplication1;
import javax.swing.JFrame;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;


class Abc extends JFrame implements ActionListener{
    JLabel l1;
    JTextField t1;
    JLabel l2;
    JTextField t2;
    JLabel l3;
    JTextField t3;
    JLabel l4;
    JTextField t4;
    JLabel l5;
    JTextField t5;
    JButton b;
   
    Abc(){
        setLayout(new FlowLayout());
        l5 = new JLabel("Please enter empoyee id : ");
        t5 = new JTextField(20);
        l1 = new JLabel("Please enter Employee Name: ");
       
        t1 = new JTextField(20);
       
        l2 = new JLabel("Please enter Employee Designation: ");
       
        t2 = new JTextField(20);
       
        l3 = new JLabel("Please enter Employee Department: ");
       
        t3 = new JTextField(20);
       
        l4 = new JLabel("Please enter Employee Salary: ");
     
        t4 = new JTextField(20);
        b = new JButton("SAVE");
        add(l5);
        add(t5);
        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(l3);
        add(t3);
        add(l4);
        add(t4);
        add(b);
        b.addActionListener(this);
       
        setSize(250,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        String ename = t1.getText();
        String edesignation =t2.getText();
        String edept = t3.getText();
        int esal = Integer.parseInt(t4.getText());
        int emp_id = Integer.parseInt(t5.getText());
        String url= "jdbc:mysql://localhost:3306/dhiraj"; 
        String username = "root"; 
        String password = ""; 
        String query =  "INSERT INTO employee (employee_id,name,designation,department,salary) VALUES ("+emp_id+",'"+ename+"','"+edesignation+"','"+edept+"',"+esal+")";
        try{
            Class.forName("com.mysql.jdbc.Driver");            
            Connection c = DriverManager.getConnection(url, username, password);        
            Statement st = c.createStatement();
            int count = st.executeUpdate(query);
            System.out.println("Number of rows affected by this query: "+ count);    
            PreparedStatement p = null;
            ResultSet rs = null;
            st.close();
            c.close();
            System.out.println("Connection closed.");
        }
        catch (ClassNotFoundException e) {
            System.err.println("JDBC Driver not found: "
                               + e.getMessage());
        }
        catch (SQLException e) {
            System.err.println("SQL Error: "
                               + e.getMessage());
        }
    }  
}
public class emp{

       public static void main(String[] args) {
                Abc obj=new Abc();
    }
   
}