package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.CardLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MainFrame extends JFrame {

    public MainFrame() {

        setTitle("Event Management System");
        setUndecorated(true);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Color navyBlue = new Color(10, 25, 74);
        Color gold = new Color(212, 175, 55);

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(navyBlue);

        JLabel heading = new JLabel("EVENT MANAGEMENT SYSTEM");
        heading.setForeground(gold);
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        headerPanel.add(heading);

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(11, 1, 5, 5));
        menuPanel.setBackground(navyBlue);

        JButton customerBtn = new JButton("Customer");
        JButton eventBtn = new JButton("Event");
        JButton vendorBtn = new JButton("Vendor");
        JButton serviceBtn = new JButton("Service");
        JButton eventServiceBtn = new JButton("Event Service");
        JButton staffBtn = new JButton("Staff");
        JButton bookingBtn = new JButton("Booking");
        JButton paymentBtn = new JButton("Payment");
        JButton eventTeamBtn = new JButton("Event Team");
        JButton invoiceBtn = new JButton("Invoice");
        JButton exitBtn = new JButton("Exit");

        JButton[] buttons = {
            customerBtn,
            eventBtn,
            vendorBtn,
            serviceBtn,
            eventServiceBtn,
            staffBtn,
            bookingBtn,
            paymentBtn,
            eventTeamBtn,
            invoiceBtn,
            exitBtn
        };

        for (JButton btn : buttons) {
            btn.setBackground(gold);
            btn.setFont(new Font("Arial", Font.BOLD, 16));
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            menuPanel.add(btn);
        }

        final CardLayout cardLayout = new CardLayout();
        final JPanel contentPanel = new JPanel(cardLayout);

        ImagePanel imagePanel = new ImagePanel("images/banner.png");

        final CustomerPanel customerPanel = new CustomerPanel();
        final EventPanel eventPanel = new EventPanel();
        final VendorPanel vendorPanel = new VendorPanel();
        final ServicePanel servicePanel = new ServicePanel();
        final EventServicePanel eventServicePanel = new EventServicePanel();
        final StaffPanel staffPanel = new StaffPanel();
        final BookingPanel bookingPanel = new BookingPanel();
        final PaymentPanel paymentPanel = new PaymentPanel();
        final EventTeamPanel eventTeamPanel = new EventTeamPanel();
        final InvoicePanel invoicePanel = new InvoicePanel();

        contentPanel.add(imagePanel, "HOME");
        contentPanel.add(customerPanel, "CUSTOMER");
        contentPanel.add(eventPanel, "EVENT");
        contentPanel.add(vendorPanel, "VENDOR");
        contentPanel.add(servicePanel, "SERVICE");
        contentPanel.add(eventServicePanel, "EVENTSERVICE");
        contentPanel.add(staffPanel, "STAFF");
        contentPanel.add(bookingPanel, "BOOKING");
        contentPanel.add(paymentPanel, "PAYMENT");
        contentPanel.add(eventTeamPanel, "EVENTTEAM");
        contentPanel.add(invoicePanel, "INVOICE");

        customerBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(contentPanel, "CUSTOMER");
                customerPanel.refreshData();
            }
        });

        eventBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(contentPanel, "EVENT");
                eventPanel.refreshData();
            }
        });

        vendorBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(contentPanel, "VENDOR");
                vendorPanel.refreshData();
            }
        });

        serviceBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(contentPanel, "SERVICE");
                servicePanel.refreshData();
            }
        });

        eventServiceBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(contentPanel, "EVENTSERVICE");
                eventServicePanel.refreshData();
            }
        });

        staffBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(contentPanel, "STAFF");
                staffPanel.refreshData();
            }
        });

        bookingBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(contentPanel, "BOOKING");
                bookingPanel.refreshData();
            }
        });

        paymentBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(contentPanel, "PAYMENT");
                paymentPanel.refreshData();
            }
        });

        eventTeamBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(contentPanel, "EVENTTEAM");
                eventTeamPanel.refreshData();
            }
        });

        invoiceBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(contentPanel, "INVOICE");
                invoicePanel.refreshData();
            }
        });

        exitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        add(headerPanel, BorderLayout.NORTH);
        add(menuPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        setVisible(true);
    }
}