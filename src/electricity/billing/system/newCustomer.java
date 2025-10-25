package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Random;

public class newCustomer extends JFrame implements ActionListener {
    JLabel heading, meternumText, customerName, meterNum, address, city, state, email, phone;
    JButton next, cancel;
    TextField nameText, addressText, cityText, stateText, emailText, phoneText;

    newCustomer() {
        super("New Customer");
        setSize(700, 500);
        setLocation(400, 200);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(252, 186, 3));
        add(panel);

        heading = new JLabel("New Customer");
        heading.setBounds(180, 10, 200, 20);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel.add(heading);

        customerName = new JLabel("Customer Name");
        customerName.setBounds(50, 80, 100, 20);
        panel.add(customerName);

        nameText = new TextField();
        nameText.setBounds(180, 80, 150, 20);
        panel.add(nameText);

        meterNum = new JLabel("Meter Number");
        meterNum.setBounds(50, 120, 100, 20);
        panel.add(meterNum);

        meternumText = new JLabel("");
        meternumText.setBounds(180, 120, 150, 20);
        panel.add(meternumText);

        Random ran = new Random();
        long number = ran.nextLong() % 1000000;
        meternumText.setText("" + Math.abs(number));

        address = new JLabel("Address");
        address.setBounds(50, 160, 100, 20);
        panel.add(address);

        addressText = new TextField();
        addressText.setBounds(180, 160, 150, 20);
        panel.add(addressText);

        city = new JLabel("City");
        city.setBounds(50, 200, 100, 20);
        panel.add(city);

        cityText = new TextField();
        cityText.setBounds(180, 200, 150, 20);
        panel.add(cityText);

        state = new JLabel("State");
        state.setBounds(50, 240, 100, 20);
        panel.add(state);

        stateText = new TextField();
        stateText.setBounds(180, 240, 150, 20);
        panel.add(stateText);

        email = new JLabel("Email");
        email.setBounds(50, 280, 100, 20);
        panel.add(email);

        emailText = new TextField();
        emailText.setBounds(180, 280, 150, 20);
        panel.add(emailText);

        phone = new JLabel("Phone");
        phone.setBounds(50, 320, 100, 20);
        panel.add(phone);

        phoneText = new TextField();
        phoneText.setBounds(180, 320, 150, 20);
        panel.add(phoneText);

        // Updated "Next" button with black background and white text
        next = new JButton("Next");
        next.setBounds(120, 390, 100, 25);
        next.setBackground(Color.WHITE);
        next.setForeground(Color.BLACK);
        next.setFont(new Font("Tahoma", Font.BOLD, 12));
        next.addActionListener(this);
        panel.add(next);

        // Updated "Cancel" buttSon with black background and white text
        cancel = new JButton("Cancel");
        cancel.setBounds(230, 390, 100, 25);
        cancel.setBackground(Color.WHITE);
        cancel.setForeground(Color.BLACK);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 12));
        cancel.addActionListener(this);
        panel.add(cancel);

        setLayout(new BorderLayout());
        add(panel, "Center");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/boy.png"));
        Image i2 = i1.getImage().getScaledInstance(230, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel imgLable = new JLabel(i3);
        add(imgLable, "West");

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == next) {
            String sname = nameText.getText();
            String smeter = meternumText.getText();
            String saddress = addressText.getText();
            String scity = cityText.getText();
            String sstate = stateText.getText();
            String semail = emailText.getText();
            String sphone = phoneText.getText();

            if (sname.isEmpty() || saddress.isEmpty() || scity.isEmpty() ||
                    sstate.isEmpty() || semail.isEmpty() || sphone.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                database c = new database();

                try {
                    ResultSet tables = c.connection.getMetaData().getTables(null, null, "new_customer", null);
                    if (!tables.next()) {
                        c.statement.execute("CREATE TABLE new_customer (" +
                                "name VARCHAR(30), " +
                                "meter_no VARCHAR(20), " +
                                "address VARCHAR(50), " +
                                "city VARCHAR(20), " +
                                "state VARCHAR(20), " +
                                "email VARCHAR(30), " +
                                "phone VARCHAR(15))");
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

                try {
                    ResultSet tables = c.connection.getMetaData().getTables(null, null, "meter_info", null);
                    if (!tables.next()) {
                        c.statement.execute("CREATE TABLE meter_info (" +
                                "meter_number VARCHAR(20), " +
                                "meter_location VARCHAR(20), " +
                                "meter_type VARCHAR(20), " +
                                "phase_code VARCHAR(20), " +
                                "bill_type VARCHAR(20), " +
                                "days VARCHAR(20))");
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

                String query_customer = "INSERT INTO new_customer VALUES('" + sname + "', '" +
                        smeter + "', '" + saddress + "', '" + scity + "', '" +
                        sstate + "', '" + semail + "', '" + sphone + "')";

                String query_signup = "INSERT INTO Signup VALUES('" + smeter + "', '', '" +
                        sname + "', '', 'Customer')";

                c.statement.executeUpdate(query_customer);
                c.statement.executeUpdate(query_signup);

                JOptionPane.showMessageDialog(null, "Customer details added successfully");
                setVisible(false);
                new meterInfo(smeter);

            } catch (Exception E) {
                E.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + E.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == cancel) {
            setVisible(false);
            new Login();
        }
    }

    public static void main(String[] args) {
        new newCustomer();
    }
}
