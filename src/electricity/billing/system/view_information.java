package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

// View Customer Information Class
public class view_information extends JFrame implements ActionListener {
    String meterNumber;
    JButton cancelButton;

    view_information(String meterNumber) {
        this.meterNumber = meterNumber;
        System.out.println("Meter number received: " + meterNumber); // Debugging line

        setBounds(350, 150, 850, 650);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("View Customer Information");
        heading.setBounds(250, 0, 500, 40);
        heading.setFont(new Font("Serif", Font.BOLD, 20));
        add(heading);

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(70, 80, 100, 20);
        add(nameLabel);

        JLabel nameText = new JLabel("");
        nameText.setBounds(200, 80, 150, 20);
        add(nameText);

        JLabel meterLabel = new JLabel("Meter Number");
        meterLabel.setBounds(70, 140, 100, 20);
        add(meterLabel);

        JLabel meterText = new JLabel("");
        meterText.setBounds(200, 140, 150, 20);
        add(meterText);

        JLabel addressLabel = new JLabel("Address");
        addressLabel.setBounds(70, 200, 100, 20);
        add(addressLabel);

        JLabel addressText = new JLabel("");
        addressText.setBounds(200, 200, 150, 20);
        add(addressText);

        JLabel cityLabel = new JLabel("City");
        cityLabel.setBounds(70, 260, 100, 20);
        add(cityLabel);

        JLabel cityText = new JLabel("");
        cityText.setBounds(200, 260, 150, 20);
        add(cityText);

        JLabel stateLabel = new JLabel("State");
        stateLabel.setBounds(500, 80, 100, 20);
        add(stateLabel);

        JLabel stateText = new JLabel("");
        stateText.setBounds(600, 80, 150, 20);
        add(stateText);

        JLabel emailLabel = new JLabel("Email");
        emailLabel.setBounds(500, 140, 100, 20);
        add(emailLabel);

        JLabel emailText = new JLabel("");
        emailText.setBounds(600, 140, 150, 20);
        add(emailText);

        JLabel phoneLabel = new JLabel("Phone");
        phoneLabel.setBounds(500, 200, 100, 20);
        add(phoneLabel);

        JLabel phoneText = new JLabel("");
        phoneText.setBounds(600, 200, 150, 20);
        add(phoneText);

        // Database connection and data retrieval
        try {
            database db = new database();

            // Check if database has records
            ResultSet countCheck = db.statement.executeQuery("SELECT COUNT(*) FROM new_customer");
            if (countCheck.next()) {
                System.out.println("Total customer records: " + countCheck.getInt(1));
            }

            // Fix: Changed 'meterno' to 'meter_no' to match the database column name
            ResultSet rs = db.statement.executeQuery("SELECT * FROM new_customer WHERE meter_no = '" + meterNumber + "'");

            System.out.println("Query executed: SELECT * FROM new_customer WHERE meter_no = '" + meterNumber + "'");

            if (rs.next()) {
                System.out.println("Customer record found!");
                nameText.setText(rs.getString("name"));
                meterText.setText(rs.getString("meter_no"));
                addressText.setText(rs.getString("address"));
                cityText.setText(rs.getString("city"));
                stateText.setText(rs.getString("state"));
                emailText.setText(rs.getString("email"));
                phoneText.setText(rs.getString("phone"));
            } else {
                System.out.println("No customer record found for meter number: " + meterNumber);
                JOptionPane.showMessageDialog(this, "No customer information found for meter number: " + meterNumber);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(220, 350, 120, 25);
        cancelButton.setBackground(new Color(24, 118, 242));
        cancelButton.setForeground(Color.BLACK);
        cancelButton.addActionListener(this);
        add(cancelButton);

        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/viewInfo.png"));
        Image image = icon.getImage().getScaledInstance(600, 300, Image.SCALE_DEFAULT);
        JLabel imgLabel = new JLabel(new ImageIcon(image));
        imgLabel.setBounds(100, 320, 600, 300);
        add(imgLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cancelButton) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new view_information("");
    }
}