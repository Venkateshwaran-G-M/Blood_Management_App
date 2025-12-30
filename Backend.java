import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.*;
import java.util.*;
import java.sql.*;
import model.*;


public class Backend extends JFrame implements ActionListener {
    //
    private final String url = "";
    private final String username = "";
    private final String password = "";
    public final String DriverClass = "";
    //
    Connection con = null;
    int D_id, R_id, A_id;
    String D_password, R_password, A_password;
    int dcount, rcount;
    JRadioButton donor, recipient, admin;
    JButton donor1, recipient1, admin1;
    String drname, drblood_group, drgender, drcity, draddress, drpassword, dr2password;
    int drage;
    String rrname, rrblood_group, rrgender, rrcity, rraddress, rrpassword, rr2password;
    int rrage;
    int did, rid;

    private String getURL() {
        return url;
    }
    private String getUsername() {
        return username;
    }
    private String getPassword() {
        return password;
    }
    private String getDriverClass() {
        return DriverClass;
    }
    public void connectToDatabase(boolean role, int a) {
        try {
            String url = getURL();
            String username = getUsername();
            String password = getPassword();
            Class.forName(getDriverClass());
            Connection con = DriverManager.getConnection(url, username, password);
            //statusLabel.setText("Status: Connected ");
            //JOptionPane.showMessageDialog(this, "Database Connected Successfully!");
            if (role && a!=1) {
                DonorVerify();
            }
            else if (!role && a!=1){
                RecipientVerify();
            }
            else {
                AdminVerify();
            }
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            JOptionPane.showMessageDialog(this, "Unable to connect to database!");
        }
    }
    public void basicConnection() {
        try {
            String url = getURL();
            String username = getUsername();
            String password = getPassword();
            Class.forName(getDriverClass());
            con = DriverManager.getConnection(url, username, password);
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM t1");
            while(rs.next()) {
                System.out.println("\nUser ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Place: " + rs.getString("place"));
            }
        }
        catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public void PrepareConnection(int usrid) {
        try {
            Class.forName(getDriverClass());
            con = DriverManager.getConnection(getURL(), getUsername(), getPassword());
            String query = "SELECT name FROM t1 WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, usrid);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                System.out.println("Name of the person with the id: " + usrid + " is - " + rs.getString("name"));
            }
        }
        catch (SQLException s) {
            System.out.println("Error: " + s.getMessage());
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            try {
                if (con!= null) {
                    con.close();
                }
            }
            catch (Exception e2) {
                //
            }
        }
    }
    public int NoDonor() {
        try {
            Class.forName(getDriverClass());
            con = DriverManager.getConnection(getURL(), getUsername(), getPassword());
            String query = "SELECT Donor_ID FROM Donor";
            Statement ps = con.createStatement();

            ResultSet rs = ps.executeQuery(query);
            while (rs.next()) {
                dcount++;
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            return dcount;
        }
    }
    public int NoRecipient() {
        try {
            Class.forName(getDriverClass());
            con = DriverManager.getConnection(getURL(), getUsername(), getPassword());
            String query = "SELECT Recipient_ID FROM Recipient";
            Statement ps = con.createStatement();

            ResultSet rs = ps.executeQuery(query);
            while(rs.next()) {
                rcount++;
            }
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            return rcount;
        }
    }
    public int CreateDID() {
        Random rand = new Random();
        int did = rand.nextInt(1, 1000);
        return did;
    }
    public int CreateRID() {
        Random rand = new Random();
        int rid = rand.nextInt(0, 1000);
        return rid;
    }

    public void SwingDemo2() {
        JFrame frame1 = new JFrame();
        JButton d2 = new JButton("Donor");
        JButton r2 = new JButton("Recipient");
        JButton a2 = new JButton("Admin");
        frame1.add(d2);
        frame1.add(r2);
        frame1.add(a2);
        //d2.addActionListener(e-> donorAnswer());
        frame1.setVisible(true);
    }
    public Backend() {
        setLayout(new GridLayout(7, 1, 10, 10));
        setTitle("Blood Management System");
        setSize(350, 350);
        setLocationRelativeTo(null);

        donor1 = new JButton("Donor");
        recipient1 = new JButton("Recipient");
        admin1 = new JButton("Admin");

        add(new JPanel());
        add(donor1);
        add(recipient1);
        add(admin1);

        donor1.addActionListener(e-> DonorPage());
        recipient1.addActionListener(e-> RecipientPage());
        admin1.addActionListener(e-> AdminPage());

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void DonorVerify() {
        try {
            Class.forName(getDriverClass());
            con = DriverManager.getConnection(getURL(), getUsername(), getPassword());
            String query = "SELECT Password FROM Donor WHERE Donor_ID = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, D_id);

            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                if(D_password.equals(rs.getString("Password"))) {
                    JOptionPane.showMessageDialog(this, "Successfully logged in as Donor!!");
                    System.out.println(rs.getString("Password"));
                    DonorDashboard();
                }
                else {
                    JOptionPane.showMessageDialog(this, "Wrong credentials \n Please try again");
                    System.out.println(rs.getString("Password"));
                    System.out.println(D_password);
                }
            }
        }
        catch (SQLException s) {
            System.out.println("Error: " + s.getMessage());
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            try {
                if (con!= null) {
                    con.close();
                }
            }
            catch (Exception e2) {
                //
            }
        }
    }
    public void DonorPage() {
        JFrame dframe = new JFrame("Donor Page");
        dframe.setSize(350, 350);
        dframe.setLayout(new GridLayout(7, 1, 10, 10));
        dframe.setLocationRelativeTo(null);

        dframe.add(new JPanel());

        JButton a1 = new JButton("     Login as Donor     ");
        dframe.add(a1);
        JButton a2 = new JButton("Register as a new Donor ");
        dframe.add(a2);
        JButton a3 = new JButton("Delete an existing Donor");
        dframe.add(a3);
        JButton a4 = new JButton("  Update Donor details  ");
        dframe.add(a4);

        a1.addActionListener(e-> DonorLoginPage());
        a2.addActionListener(e-> DonorRegisterPage());
        a3.addActionListener(e-> DeleteDonorPage());
        a4.addActionListener(e-> DonorUpdateOptions());
        dframe.setVisible(true);
    }
    public void DonorLoginPage() {
        JFrame dlframe = new JFrame();
        dlframe.setSize(350, 350);
        dlframe.setLayout(new GridLayout(6, 2, 10, 20));
        dlframe.setTitle("Donor Login Page");
        dlframe.setLocationRelativeTo(null);

        JLabel title = new JLabel("Donor Login");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        dlframe.add(title);

        JPanel p1 = new JPanel();
        dlframe.add(p1);

        dlframe.add(new JLabel("Donor ID: "));
        JTextArea id = new JTextArea();
        dlframe.add(id);

        dlframe.add(new JLabel("Password: "));
        JPasswordField pw = new JPasswordField();
        dlframe.add(pw);

        JButton t3 = new JButton("Submit");
        dlframe.add(t3);

        t3.addActionListener(e-> {
            try {
                String d_id = id.getText();
                D_id = Integer.valueOf(d_id);

                char[] Dpassword = pw.getPassword();
                D_password = new String(Dpassword);

            } catch (Exception e2) {
                System.out.println("Error: " + e2.getMessage());
            }
            finally {
                connectToDatabase(true, 0);
            }
        });
        dlframe.setVisible(true);
    }
    public void DonorRegisterPage() {
        JFrame drframe = new JFrame();
        drframe.setSize(350, 350);
        drframe.setLayout(new GridLayout(10, 2, 10, 10));
        drframe.setTitle("Donor Registration Page");
        drframe.setLocationRelativeTo(null);

        JLabel t0 = new JLabel("Donor Registration");
        t0.setFont(new Font("Arial", Font.BOLD, 17));
        drframe.add(t0);

        JPanel p1 = new JPanel();
        drframe.add(p1);

        //Unique ID generated by random() method while registration
        drframe.add(new JLabel("Name: "));
        JTextArea drt1 = new JTextArea();
        drframe.add(drt1);

        drframe.add(new JLabel("Blood group: "));
        JTextArea drt2 = new JTextArea();
        drframe.add(drt2);

        drframe.add(new JLabel("Age: "));
        JTextArea drt3 = new JTextArea();
        drframe.add(drt3);

        drframe.add(new JLabel("Gender: "));
        JTextArea drt4 = new JTextArea();
        drframe.add(drt4);

        drframe.add(new JLabel("City: "));
        JTextArea drt5 = new JTextArea();
        drframe.add(drt5);

        drframe.add(new JLabel("Address: "));
        JTextArea drt6 = new JTextArea();
        drframe.add(drt6);

        drframe.add(new JLabel("Password: "));
        JPasswordField drt7 = new JPasswordField();
        drframe.add(drt7);

        drframe.add(new JLabel("Re-Enter Password: "));
        JPasswordField drt8 = new JPasswordField();
        drframe.add(drt8);

        JButton drb1 = new JButton("Submit");
        drframe.add(drb1);

        drb1.addActionListener(e-> {
            try {
                drname = drt1.getText();
                drblood_group = drt2.getText();
                drgender = drt4.getText();
                drcity = drt5.getText();
                draddress = drt6.getText();

                String age = drt3.getText();
                drage = Integer.valueOf(age);

                char[] dpassword = drt7.getPassword();
                drpassword = new String(dpassword);

                char[] d2password = drt8.getPassword();
                dr2password = new String(d2password);

                if (!drpassword.equals(dr2password)) {
                    JOptionPane.showMessageDialog(this, "The password does not match");
                }
                else {
                    //Donor.setBloodGroup()
                    AddDonor();
                    DonorDashboard();
                }
            } catch (Exception e2) {
                System.out.println("Error: " + e2.getMessage());
            }
        });
        drframe.setVisible(true);
    }
    public void DeleteDonorPage() {
        JFrame ddframe = new JFrame();
        ddframe.setSize(350, 350);
        ddframe.setLayout(new GridLayout(5, 2, 10, 10));
        ddframe.setTitle("Donor Deletion Page");
        ddframe.setLocationRelativeTo(null);

        JLabel l1 = new JLabel("Donor Deletion");
        l1.setFont(new Font("Arial", Font.BOLD, 18));
        ddframe.add(l1);

        JPanel p1 = new JPanel();
        ddframe.add(p1);

        ddframe.add(new JLabel("ID: "));
        JTextArea t1 = new JTextArea();
        ddframe.add(t1);

        ddframe.add(new JLabel("Name: "));
        JTextArea t2 = new JTextArea();
        ddframe.add(t2);

        ddframe.add(new JLabel("Password: "));
        JPasswordField t3 = new JPasswordField();
        ddframe.add(t3);

        JButton t4 = new JButton("Delete");
        ddframe.add(t4);

        t4.addActionListener(e-> {
            try{
                String ddid = t1.getText();
                int dd2id = Integer.valueOf(ddid);

                char[] ddpassword = t3.getPassword();
                String dd2password = new String(ddpassword);

                Class.forName(getDriverClass());
                con = DriverManager.getConnection(getURL(), getUsername(), getPassword());
                String query = "DELETE FROM Donor WHERE Donor_ID = ?, Password = ?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, dd2id);
                ps.setString(2, dd2password);

                ps.executeUpdate();
            }
            catch (Exception e2) {
                System.out.println("Error: " + e2.getMessage());
            }
        });

        ddframe.setVisible(true);
    }
    public void DonorUpdateOptions() {
        JFrame dupframe = new JFrame();
        dupframe.setSize(350, 350);
        dupframe.setLayout(new GridLayout(5, 1, 10, 10));
        dupframe.setTitle("Updation Page");
        dupframe.setLocationRelativeTo(null);

        JLabel t1 = new JLabel("Donor Updation Options");
        t1.setFont(new Font("Arial", Font.BOLD, 18));
        dupframe.add(t1);

        JButton t2 = new JButton("Change password");
        dupframe.add(t2);

        JButton t3 = new JButton("Change other details");
        dupframe.add(t3);

        t2.addActionListener(e-> DonorPasswordUpdate());
        t3.addActionListener(e-> UpdateDonorPage());
        dupframe.setVisible(true);
    }
    public void UpdateDonorPage() {
        JFrame duframe = new JFrame();
        duframe.setSize(350, 350);
        duframe.setLayout(new GridLayout(11, 2, 10, 10));
        duframe.setTitle("Donor Details Update Page");
        duframe.setLocationRelativeTo(null);

        JLabel t1 = new JLabel("Update Details");
        t1.setFont(new Font("Arial", Font.BOLD, 18));
        duframe.add(t1);
        JPanel p1 = new JPanel();
        duframe.add(p1);

        duframe.add(new JLabel("ID: "));
        JTextArea t2 = new JTextArea();
        duframe.add(t2);

        duframe.add(new JLabel("Password: "));
        JPasswordField t3 = new JPasswordField();
        duframe.add(t3);

        JLabel t4 = new JLabel("To be updated");
        t4.setFont(new Font("Arial", Font.BOLD, 16));
        duframe.add(t4);
        JPanel p3 = new JPanel();
        duframe.add(p3);

        duframe.add(new JLabel("Name: "));
        JTextArea t5 = new JTextArea();
        duframe.add(t5);

        duframe.add(new JLabel("Blood Group: "));
        JTextArea t6 = new JTextArea();
        duframe.add(t6);

        duframe.add(new JLabel("Age: "));
        JTextArea t7 = new JTextArea();
        duframe.add(t7);

        duframe.add(new JLabel("Gender: "));
        JTextArea t8 = new JTextArea();
        duframe.add(t8);

        duframe.add(new JLabel("City: "));
        JTextArea t9 = new JTextArea();
        duframe.add(t9);

        duframe.add(new JLabel("Address: "));
        JTextArea t10 = new JTextArea();
        duframe.add(t10);

        JButton t11 = new JButton("Update");
        duframe.add(t11);

        t11.addActionListener(e-> {
            try {
                String duid = t2.getText();
                int du2id = Integer.parseInt(duid);

                char[] dupassword = t3.getPassword();
                String du2password = new String(dupassword);

                String duname = t5.getText();
                String dub_group = t6.getText();
                String duage = t7.getText();
                String dugender = t8.getText();
                String ducity = t9.getText();
                String duaddress = t10.getText();

                Class.forName(getDriverClass());
                con = DriverManager.getConnection(getURL(), getUsername(), getPassword());
                String query = "SELECT Password FROM Donor WHERE Donor_ID = ?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, du2id);

                ResultSet rs = ps.executeQuery();
                while(rs.next()) {
                    if (!du2password.equals(rs.getString("Password"))) {
                        JOptionPane.showMessageDialog(this, "Incorrect credentials");
                    } else {
                        String query2 = "UPDATE Donor SET Name = ?, Blood_Group = ?, Age = ?, Gender = ?, City = ?, Address = ? WHERE Donor_ID = ? ";
                        PreparedStatement ps2 = con.prepareStatement(query2);
                        ps2.setString(1, duname);
                        ps2.setString(2, dub_group);
                        ps2.setString(3, duage);
                        ps2.setString(4, dugender);
                        ps2.setString(5, ducity);
                        ps2.setString(6, duaddress);

                        ps2.executeUpdate();
                        JOptionPane.showMessageDialog(this, "Details updated successfully");
                    }
                }
            }
            catch (Exception e2) {

            }
        });

        duframe.setVisible(true);
    }
    public void DonorPasswordUpdate() {
        JFrame dpframe = new JFrame("Password Updation Page");
        dpframe.setSize(350, 350);
        dpframe.setLayout(new GridLayout(6, 2, 10, 10));
        dpframe.setLocationRelativeTo(null);

        JLabel t1 = new JLabel("Password Change");
        t1.setFont(new Font("Arial", Font.BOLD, 18));
        dpframe.add(t1);
        JPanel p1 = new JPanel();
        dpframe.add(p1);

        dpframe.add(new JLabel("Existing password: "));
        JPasswordField t2 = new JPasswordField();
        dpframe.add(t2);

        dpframe.add(new JLabel("New password: "));
        JPasswordField t3 = new JPasswordField();
        dpframe.add(t3);

        dpframe.add(new JLabel("Re-Enter New Passwordl: "));
        JPasswordField t4 = new JPasswordField();
        dpframe.add(t4);

        JButton t5 = new JButton("Update");
        dpframe.add(t5);

        dpframe.setVisible(true);
    }
    public void DonorDashboard() {
        JFrame ddframe = new JFrame("Donor Dashboard");
        ddframe.setSize(350, 350);
        ddframe.setLayout(new GridLayout( 10, 2, 10, 10));
        ddframe.setLocationRelativeTo(null);

        JLabel t1 = new JLabel("Dashboard");
        t1.setFont(new Font("Arial", Font.BOLD, 18));
        ddframe.add(t1);

        ddframe.add(new JPanel());

        JLabel t2 = new JLabel("Donor ID: " + did);
        ddframe.add(t2);
        ddframe.add(new JPanel());

        JButton t3 = new JButton("Donate Blood");
        ddframe.add(t3);

        t3.addActionListener(e-> {
            try {
                JFrame donateframe = new JFrame("Donate Blood");
                donateframe.setSize(200, 200);
                donateframe.setLayout(new GridLayout(7, 2, 10 ,10));
                donateframe.setLocationRelativeTo(null);

                donateframe.add(new JLabel("Blood Group: "));
                JTextArea d1 = new JTextArea();
                donateframe.add(d1);

                donateframe.add(new JLabel("No. of units: "));
                JTextArea d2 = new JTextArea();
                donateframe.add(d2);

                JButton d3 = new JButton("Donate");
                donateframe.add(d3);

                d3.addActionListener(e2-> {
                    try {
                        String a = d2.getText();
                        int units = Integer.valueOf(a);

                        String b_group = d1.getText();

                        Class.forName(getDriverClass());
                        con = DriverManager.getConnection(getURL(), getUsername(), getPassword());
                        String query = "UPDATE Blood_Stock SET units = (units + ?) WHERE Blood_Group = ?";
                        PreparedStatement ps = con.prepareStatement(query);
                        ps.setInt(1, units);
                        ps.setString(2, b_group);

                        ps.executeUpdate();

                        JOptionPane.showMessageDialog(this, "Successfully donated " + units + "units of blood!");
                    }
                    catch (Exception e3) {
                        System.out.println("Error");
                    }
                });

                donateframe.setVisible(true);
            }
            catch (Exception e2) {

            }
        });

        ddframe.setVisible(true);
    }
    public void AddDonor() {
        try {
            Class.forName(getDriverClass());
            con = DriverManager.getConnection(getURL(), getUsername(), getPassword());
            String query = "INSERT INTO Donor (Donor_ID, Name, Blood_Group, Age, Gender, City, Address, Password) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, CreateDID());
            ps.setString(2, drname);
            ps.setString(3, drblood_group);
            ps.setInt(4, drage);
            ps.setString(5, drgender);
            ps.setString(6, drcity);
            ps.setString(7, draddress);
            ps.setString(8, drpassword);

            ps.executeUpdate();
            JOptionPane.showInputDialog(this, "Registered as Donor!");
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void RecipientVerify() {
        try {
            System.out.println(R_id);
            Class.forName(getDriverClass());
            con = DriverManager.getConnection(getURL(), getUsername(), getPassword());
            String query = "SELECT Password FROM Recipient WHERE Recipient_ID = ?";
            PreparedStatement ps2 = con.prepareStatement(query);
            ps2.setInt(1, R_id);

            ResultSet rs2 = ps2.executeQuery();
            while(rs2.next()) {
                if(R_password.equals(rs2.getString("Password"))) {
                    JOptionPane.showMessageDialog(this, "Successfully logged in as Recipient!!");
                    System.out.println(rs2.getString("Password"));
                    RecipientDashboard();
                }
                else {
                    JOptionPane.showMessageDialog(this, "Wrong credentials \n Please try again");
                    System.out.println(rs2.getString("Password"));
                    System.out.println(R_password);
                }
            }
        }
        catch (SQLException s) {
            System.out.println("Error: " + s.getMessage());
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            try {
                if (con!= null) {
                    con.close();
                }
            }
            catch (Exception e2) {
                //
            }
        }
    }
    public void RecipientPage() {
        JFrame rframe = new JFrame("Recipient Page");
        rframe.setSize(350, 350);
        rframe.setLayout(new GridLayout(7, 1, 10, 10));
        rframe.setLocationRelativeTo(null);

        rframe.add(new JPanel());
        JButton b1 = new JButton("Login as a Recipient");
        rframe.add(b1);
        JButton b2 = new JButton("Register as a new Recipient");
        rframe.add(b2);
        JButton b3 = new JButton("Update Recipient Details");
        rframe.add(b3);

        b1.addActionListener(e-> RecipientLoginPage());
        b2.addActionListener(e-> RecipientRegisterPage());
        b3.addActionListener(e-> RecipientUpdateOptions());

        rframe.setVisible(true);
    }
    public void RecipientLoginPage() {
        JFrame rlframe = new JFrame();
        rlframe.setSize(350, 350);
        rlframe.setLayout(new GridLayout(6, 2, 10, 20));
        rlframe.setTitle("Recipient Login Page");
        rlframe.setLocationRelativeTo(null);

        JLabel title = new JLabel("Recipient Login");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        rlframe.add(title);

        JPanel p1 = new JPanel();
        rlframe.add(p1);

        rlframe.add(new JLabel("Recipient ID: "));
        JTextArea id = new JTextArea();
        rlframe.add(id);

        rlframe.add(new JLabel("Password: "));
        JPasswordField pw = new JPasswordField();
        rlframe.add(pw);

        JButton t3 = new JButton("Submit");
        rlframe.add(t3);

        t3.addActionListener(e-> {
            try {
                String r_id = id.getText();
                R_id = Integer.valueOf(r_id);

                char[] Rpassword = pw.getPassword();
                R_password = new String(Rpassword);
            }
            catch (Exception e2){
                System.out.println("Error: " + e2.getMessage());
            }
            finally {
                connectToDatabase(false, 0);
            }
        });

        rlframe.setVisible(true);
    }
    public void RecipientRegisterPage() {
        JFrame rrframe = new JFrame();
        rrframe.setSize(350, 350);
        rrframe.setLayout(new GridLayout(10, 2, 10, 10));
        rrframe.setTitle("Recipient Registration Page");
        rrframe.setLocationRelativeTo(null);

        JLabel t0 = new JLabel("Recipient Register");
        t0.setFont(new Font("Arial", Font.BOLD, 17));
        rrframe.add(t0);

        JPanel p1 = new JPanel();
        rrframe.add(p1);

        //Unique ID generated by random() method while registration
        rrframe.add(new JLabel("Name: "));
        JTextArea rrt1 = new JTextArea();
        rrframe.add(rrt1);

        rrframe.add(new JLabel("Blood group: "));
        JTextArea rrt2 = new JTextArea();
        rrframe.add(rrt2);

        rrframe.add(new JLabel("Age: "));
        JTextArea rrt3 = new JTextArea();
        rrframe.add(rrt3);

        rrframe.add(new JLabel("Gender: "));
        JTextArea rrt4 = new JTextArea();
        rrframe.add(rrt4);

        rrframe.add(new JLabel("City: "));
        JTextArea rrt5 = new JTextArea();
        rrframe.add(rrt5);

        rrframe.add(new JLabel("Address: "));
        JTextArea rrt6 = new JTextArea();
        rrframe.add(rrt6);

        rrframe.add(new JLabel("Password: "));
        JPasswordField rrt7 = new JPasswordField();
        rrframe.add(rrt7);

        rrframe.add(new JLabel("Re-Enter Password: "));
        JPasswordField rrt8 = new JPasswordField();
        rrframe.add(rrt8);

        JButton rrb1 = new JButton("Submit");
        rrframe.add(rrb1);

        rrb1.addActionListener(e-> {
            try {
                rrname = rrt1.getText();
                rrblood_group = rrt2.getText();
                rrgender = rrt4.getText();
                rrcity = rrt5.getText();
                rraddress = rrt6.getText();

                String age = rrt3.getText();
                rrage = Integer.valueOf(age);

                char[] rpassword = rrt7.getPassword();
                rrpassword = new String(rpassword);

                char[] r2password = rrt8.getPassword();
                rr2password = new String(r2password);

                if (!rrpassword.equals(rr2password)) {
                    JOptionPane.showMessageDialog(this, "The password does not match");
                }
                else {
                    AddRecipient();
                    RecipientDashboard();
                }
            } catch (Exception e2) {
                System.out.println("Error: " + e2.getMessage());
            }
        });

        rrframe.setVisible(true);
    }
    public void RecipientUpdateOptions() {
        JFrame rupframe = new JFrame();
        rupframe.setSize(350, 350);
        rupframe.setLayout(new GridLayout(5, 1, 10, 10));
        rupframe.setTitle("Updation Page");
        rupframe.setLocationRelativeTo(null);

        JLabel t1 = new JLabel("Recipient Updation Options");
        t1.setFont(new Font("Arial", Font.BOLD, 18));
        rupframe.add(t1);

        JButton t2 = new JButton("Change password");
        rupframe.add(t2);

        JButton t3 = new JButton("Change other details");
        rupframe.add(t3);

        t2.addActionListener(e-> RecipientPasswordUpdate());
        t3.addActionListener(e-> UpdateRecipientPage());
        rupframe.setVisible(true);
    }
    public void RecipientPasswordUpdate() {
        JFrame rpframe = new JFrame("Password Updation Page");
        rpframe.setSize(350, 350);
        rpframe.setLayout(new GridLayout(6, 2, 10, 10));
        rpframe.setLocationRelativeTo(null);

        JLabel t1 = new JLabel("Password Change");
        t1.setFont(new Font("Arial", Font.BOLD, 18));
        rpframe.add(t1);
        JPanel p1 = new JPanel();
        rpframe.add(p1);

        rpframe.add(new JLabel("Existing password: "));
        JPasswordField t2 = new JPasswordField();
        rpframe.add(t2);

        rpframe.add(new JLabel("New password: "));
        JPasswordField t3 = new JPasswordField();
        rpframe.add(t3);

        rpframe.add(new JLabel("Re-Enter New Passwordl: "));
        JPasswordField t4 = new JPasswordField();
        rpframe.add(t4);

        JButton t5 = new JButton("Update");
        rpframe.add(t5);

        rpframe.setVisible(true);
    }
    public void UpdateRecipientPage() {
        JFrame ruframe = new JFrame();
        ruframe.setSize(350, 350);
        ruframe.setLayout(new GridLayout(11, 2, 10, 10));
        ruframe.setTitle("Donor Details Update Page");
        ruframe.setLocationRelativeTo(null);

        JLabel t1 = new JLabel("Update Details");
        t1.setFont(new Font("Arial", Font.BOLD, 18));
        ruframe.add(t1);
        JPanel p1 = new JPanel();
        ruframe.add(p1);

        ruframe.add(new JLabel("ID: "));
        JTextArea t2 = new JTextArea();
        ruframe.add(t2);

        ruframe.add(new JLabel("Password: "));
        JPasswordField t3 = new JPasswordField();
        ruframe.add(t3);

        JLabel t4 = new JLabel("To be updated");
        t4.setFont(new Font("Arial", Font.BOLD, 16));
        ruframe.add(t4);
        JPanel p3 = new JPanel();
        ruframe.add(p3);

        ruframe.add(new JLabel("Name: "));
        JTextArea t5 = new JTextArea();
        ruframe.add(t5);

        ruframe.add(new JLabel("Blood Group: "));
        JTextArea t6 = new JTextArea();
        ruframe.add(t6);

        ruframe.add(new JLabel("Age: "));
        JTextArea t7 = new JTextArea();
        ruframe.add(t7);

        ruframe.add(new JLabel("Gender: "));
        JTextArea t8 = new JTextArea();
        ruframe.add(t8);

        ruframe.add(new JLabel("City: "));
        JTextArea t9 = new JTextArea();
        ruframe.add(t9);

        ruframe.add(new JLabel("Address: "));
        JTextArea t10 = new JTextArea();
        ruframe.add(t10);

        JButton t11 = new JButton("Update");
        ruframe.add(t11);

        t11.addActionListener(e-> {
            try {
                String ruid = t2.getText();
                int ru2id = Integer.parseInt(ruid);

                char[] rupassword = t3.getPassword();
                String ru2password = new String(rupassword);

                String runame = t5.getText();
                String rub_group = t6.getText();
                String ruage = t7.getText();
                String rugender = t8.getText();
                String rucity = t9.getText();
                String ruaddress = t10.getText();

                Class.forName(getDriverClass());
                con = DriverManager.getConnection(getURL(), getUsername(), getPassword());
                String query = "SELECT Password FROM Recipient WHERE Donor_ID = ?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, ru2id);

                ResultSet rs = ps.executeQuery();
                while(rs.next()) {
                    if (!ru2password.equals(rs.getString("Password"))) {
                        JOptionPane.showMessageDialog(this, "Incorrect credentials");
                    } else {
                        String query3 = "UPDATE Donor SET Name = ?, Blood_Group = ?, Age = ?, Gender = ?, City = ?, Address = ? WHERE Recipient_ID = ? ";
                        PreparedStatement ps3 = con.prepareStatement(query3);
                        ps3.setString(1, runame);
                        ps3.setString(2, rub_group);
                        ps3.setString(3, ruage);
                        ps3.setString(4, rugender);
                        ps3.setString(5, rucity);
                        ps3.setString(6, ruaddress);

                        ps3.executeUpdate();
                        JOptionPane.showMessageDialog(this, "Details updated successfully");
                    }
                }
            }
            catch (Exception e2) {

            }
        });

        ruframe.setVisible(true);
    }
    public void RecipientDashboard() {
        JFrame rdframe = new JFrame("Recipient Dashboard");
        rdframe.setSize(350, 350);
        rdframe.setLayout(new GridLayout( 10, 2, 10, 10));
        rdframe.setLocationRelativeTo(null);

        JLabel t1 = new JLabel("Dashboard");
        t1.setFont(new Font("Arial", Font.BOLD, 18));
        rdframe.add(t1);

        rdframe.add(new JPanel());

        JLabel t2 = new JLabel("Recipient ID: " + rid);
        rdframe.add(t2);

        JButton t3 = new JButton("Request blood");
        rdframe.add(t3);

        t3.addActionListener(e-> {
            try {
                JFrame requestframe = new JFrame("Request blood");
                requestframe.setSize(200, 200);
                requestframe.setLayout(new GridLayout(7, 2, 10, 10));
                requestframe.setLocationRelativeTo(null);

                requestframe.add(new JLabel("Blood group: "));
                JTextArea r1 = new JTextArea();
                requestframe.add(r1);

                requestframe.add(new JLabel("Units: "));
                JTextArea r2 = new JTextArea();
                requestframe.add(r2);

                JButton r3 = new JButton("Request");
                requestframe.add(r3);

                r3.addActionListener(e2-> {
                    try {
                        String a = r2.getText();
                        int units = Integer.valueOf(a);

                        String b_group = r1.getText();

                        Class.forName(getDriverClass());
                        con = DriverManager.getConnection(getURL(), getUsername(), getPassword());
                        String query = "UPDATE Blood_Stock SET units = (units - ?) WHERE Blood_Group = ?";
                        PreparedStatement ps = con.prepareStatement(query);
                        ps.setInt(1, units);
                        ps.setString(2, b_group);

                        ps.executeUpdate();

                        JOptionPane.showMessageDialog(this, "Successfully received " + units + "units of blood!");
                    }
                    catch (Exception e3) {
                        System.out.println("Error");
                    }
                });

                requestframe.setVisible(true);

            }
            catch (Exception e2) {
                System.out.println("Error");
            }
        });

        rdframe.setVisible(true);
    }
    public void AddRecipient() {
        try {
            Class.forName(getDriverClass());
            con = DriverManager.getConnection(getURL(), getUsername(), getPassword());
            String query = "INSERT INTO Recipient (Recipient_ID, Name, Blood_Group, Age, Gender, City, Address, Password) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, CreateRID());
            ps.setString(2, rrname);
            ps.setString(3, rrblood_group);
            ps.setInt(4, rrage);
            ps.setString(5, rrgender);
            ps.setString(6, rrcity);
            ps.setString(7, rraddress);
            ps.setString(8, rrpassword);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Registered as Recipient!");
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void AdminPage() {
        //JButton searchDonor
        JFrame aframe = new JFrame("Admin Login Page");
        aframe.setSize(350, 350);
        aframe.setLayout(new GridLayout( 6, 2, 10, 10));
        aframe.setLocationRelativeTo(null);

        JLabel t1 = new JLabel("Admin Login");
        t1.setFont(new Font("Arial", Font.BOLD, 18));
        aframe.add(t1);
        JPanel t2 = new JPanel();
        aframe.add(t2);

        aframe.add(new JLabel("Admin ID: "));
        JTextArea t3 = new JTextArea();
        aframe.add(t3);

        aframe.add(new JLabel("Password: "));
        JPasswordField t4 = new JPasswordField();
        aframe.add(t4);

        JButton t5 = new JButton("Login");
        aframe.add(t5);

        t5.addActionListener(e-> {
            try {
                String d_id = t3.getText();
                A_id = Integer.valueOf(d_id);

                char[] Dpassword = t4.getPassword();
                A_password = new String(Dpassword);

            } catch (Exception e2) {
                System.out.println("Error: " + e2.getMessage());
            }
            finally {
                connectToDatabase(true, 1);
            }
        });;

        aframe.setVisible(true);
    }
    public void AdminVerify() {
        try {
            System.out.println(A_id);
            Class.forName(getDriverClass());
            con = DriverManager.getConnection(getURL(), getUsername(), getPassword());
            String query = "SELECT Password FROM Admin WHERE Admin_ID = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, A_id);

            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                if(A_password.equals(rs.getString("Password"))) {
                    JOptionPane.showMessageDialog(this, "Successfully logged in as Admin!!");
                    System.out.println(rs.getString("Password"));
                    AdminDashboard();
                }
                else {
                    JOptionPane.showMessageDialog(this, "Wrong credentials \n Please try again");
                    System.out.println(rs.getString("Password"));
                    System.out.println(A_password);
                }
            }
        }
        catch (SQLException s) {
            System.out.println("Error: " + s.getMessage());
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            try {
                if (con!= null) {
                    con.close();
                }
            }
            catch (Exception e2) {
                //
            }
        }
    }
    public void AdminDashboard() {
        JFrame adframe = new JFrame("Admin Dashboard");
        adframe.setSize(350, 350);
        adframe.setLayout(new GridLayout( 8, 2, 10, 10));
        adframe.setLocationRelativeTo(null);

        JLabel t1 = new JLabel("Logged in as: Administrator!");
        t1.setFont(new Font("Arial", Font.BOLD, 16));
        adframe.add(t1);
        JLabel t2 = new JLabel("Admin ID: " + A_id);
        adframe.add(t2);

        JLabel t3 = new JLabel("No. of Donors: " + NoDonor());
        adframe.add(t3);

        JLabel t4 = new JLabel("No. of Recipients: " + NoRecipient());
        adframe.add(t4);

        adframe.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        int admin_no = 0;
        int donor_no = 0;
        int recipient_no = 0;
        String confirm1 = "";
        String confirm2 = "";
        JLabel statusLabel2 = new JLabel();

        if (admin.isSelected()) {
            admin_no += 1;
            confirm1 += "Logged in as administrator!\n";
            JOptionPane.showMessageDialog(this, confirm1 + "\nAuthorized Personnels: " + admin_no);
        }
        else if (donor.isSelected()) {
            donor_no += 1;
            confirm2 += "Registered in as a donor!\n";
            statusLabel2.setText(confirm2 + "\nDonors: " + donor_no);
        }
        else if (recipient.isSelected()) {
            recipient_no += 1;
            confirm2 += "Registered in as a recipient!\n";
            statusLabel2.setText(confirm2 + "\nRecipients: " + recipient_no);
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Backend u1 = new Backend();
        input.close();
    }
}