package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

public class payment_bill extends JFrame implements ActionListener {
    JButton back;
    String meter;

    payment_bill(String meter) {
        this.meter = meter;

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setLayout(null);
        topPanel.setPreferredSize(new Dimension(800, 60));
        topPanel.setBackground(new Color(240, 240, 240));

        JLabel heading = new JLabel("Payment Gateway");
        heading.setFont(new Font("Tahoma", Font.BOLD, 24));
        heading.setBounds(300, 10, 250, 30);
        topPanel.add(heading);

        back = new JButton("Back");
        back.setBounds(700, 15, 80, 30);
        back.setBackground(Color.WHITE);
        back.setForeground(Color.BLACK);
        back.addActionListener(this);
        topPanel.add(back);

        add(topPanel, BorderLayout.NORTH);

        JEditorPane j = new JEditorPane();
        j.setEditable(false);

        try {
            // Properly set the Paytm URL
            j.setPage("https://paytm.com/online-payments");

            // Alternative method to open in system browser if the embedded browser fails
            openPaytmInBrowser();

        } catch (Exception e) {
            e.printStackTrace();
            j.setContentType("text/html");
            j.setText("<html>" +
                    "<body style='font-family: Arial, sans-serif; padding: 20px;'>" +
                    "<div style='text-align: center;'>" +
                    "<h1>Payment Gateway</h1>" +
                    "<p style='font-size: 16px;'>Redirecting to Paytm...</p>" +
                    "<p style='font-size: 14px;'>If you're not redirected automatically, please click the button below:</p>" +
                    "<button onclick=\"window.location.href='https://paytm.com/online-payments'\" " +
                    "style='padding: 10px 20px; background-color: #002970; color: white; " +
                    "border: none; border-radius: 4px; cursor: pointer; font-size: 16px;'>Go to Paytm</button>" +
                    "<div style='margin-top: 40px; padding: 20px; background-color: #f0f0f0; border-radius: 10px;'>" +
                    "<h2>Payment Details</h2>" +
                    "<p><strong>Meter Number:</strong> " + meter + "</p>" +
                    "<p><strong>Amount:</strong> As per selected bill</p>" +
                    "<p><strong>Status:</strong> Pending</p>" +
                    "</div>" +
                    "</div>" +
                    "</body>" +
                    "</html>");

            // Try to open in system browser as fallback
            openPaytmInBrowser();
        }

        JScrollPane scrollPane = new JScrollPane(j);
        add(scrollPane, BorderLayout.CENTER);

        setSize(800, 600);
        setLocation(400, 150);
        setTitle("Bill Payment - Redirecting to Paytm");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    /**
     * Opens the Paytm website in the system's default browser
     */
    private void openPaytmInBrowser() {
        try {
            Desktop desktop = Desktop.getDesktop();
            if (desktop.isSupported(Desktop.Action.BROWSE)) {
                desktop.browse(new URI("https://paytm.com/online-payments"));
            }
        } catch (IOException | URISyntaxException ex) {
            JOptionPane.showMessageDialog(this,
                    "Unable to open Paytm in browser. Please visit https://paytm.com/online-payments manually.",
                    "Browser Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == back) {
            setVisible(false);
            new pay_bill(meter);
        }
    }

    public static void main(String[] args) {
        new payment_bill("");
    }
}