package view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import controller.InvoiceController;

public class InvoicePanel extends JPanel {

    private static final Color DARK_BLUE  = new Color(13, 31, 69);
    private static final Color GOLD       = new Color(212, 175, 55);
    private static final Color WHITE      = Color.WHITE;
    private static final Color LIGHT_GREY = new Color(245, 245, 250);
    private static final Color BLUE_BTN   = new Color(30, 90, 180);
    private static final Color GREEN      = new Color(34, 139, 34);

    private JTextField txtSearch;
    private JButton btnSearch;
    private JButton btnOpen;
    private JTable table;
    private DefaultTableModel model;
    private InvoiceController controller;

    public InvoicePanel() {

        controller = new InvoiceController();
        setLayout(null);
        setBackground(LIGHT_GREY);

        // =============================================
        // TITLE
        // =============================================
        JLabel lblTitle = new JLabel("Invoice Management");
        lblTitle.setBounds(0, 0, 1100, 45);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(WHITE);
        lblTitle.setOpaque(true);
        lblTitle.setBackground(DARK_BLUE);
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        add(lblTitle);

        // =============================================
        // SEARCH CARD
        // =============================================
        JPanel searchCard = new JPanel();
        searchCard.setLayout(null);
        searchCard.setBounds(30, 60, 700, 65);
        searchCard.setBackground(WHITE);
        searchCard.setBorder(BorderFactory.createLineBorder(GOLD, 2));
        add(searchCard);

        JLabel lblSearch = new JLabel("Booking ID :");
        lblSearch.setBounds(20, 17, 110, 30);
        lblSearch.setFont(new Font("Arial", Font.BOLD, 14));
        lblSearch.setForeground(DARK_BLUE);
        searchCard.add(lblSearch);

        txtSearch = new JTextField();
        txtSearch.setBounds(135, 17, 250, 32);
        txtSearch.setFont(new Font("Arial", Font.PLAIN, 14));
        txtSearch.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        searchCard.add(txtSearch);

        btnSearch = makeButton("Search", BLUE_BTN);
        btnSearch.setBounds(400, 16, 120, 32);
        btnSearch.setFont(new Font("Arial", Font.BOLD, 13));
        searchCard.add(btnSearch);

        btnOpen = makeButton("Open Invoice", GREEN);
        btnOpen.setBounds(535, 16, 145, 32);
        btnOpen.setFont(new Font("Arial", Font.BOLD, 13));
        searchCard.add(btnOpen);

        // =============================================
        // TABLE
        // =============================================
        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        model.addColumn("Booking ID");
        model.addColumn("Customer");
        model.addColumn("Event");
        model.addColumn("Booking Date");
        model.addColumn("Status");

        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(30);
        table.setGridColor(new Color(220, 220, 220));
        table.setSelectionBackground(GOLD);
        table.setSelectionForeground(DARK_BLUE);
        table.setBackground(WHITE);

        // Table header style
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 13));
        header.setBackground(DARK_BLUE);
        header.setForeground(GOLD);
        header.setPreferredSize(new java.awt.Dimension(0, 38));

        // Alternating row colors + Status column color
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(
                    JTable t, Object value, boolean isSelected,
                    boolean hasFocus, int row, int col) {
                super.getTableCellRendererComponent(
                        t, value, isSelected, hasFocus, row, col);

                if (!isSelected) {
                    setBackground(row % 2 == 0 ? WHITE : new Color(240, 245, 255));
                    setForeground(DARK_BLUE);

                    // Status column pe color
                    if (col == 4 && value != null) {
                        String status = value.toString();
                        if (status.equalsIgnoreCase("Paid")) {
                            setForeground(new Color(34, 139, 34));   // Green
                            setFont(new Font("Arial", Font.BOLD, 13));
                        } else if (status.equalsIgnoreCase("Partial")) {
                            setForeground(new Color(200, 120, 0));   // Orange
                            setFont(new Font("Arial", Font.BOLD, 13));
                        } else if (status.equalsIgnoreCase("Unpaid")) {
                            setForeground(new Color(180, 30, 30));   // Red
                            setFont(new Font("Arial", Font.BOLD, 13));
                        }
                    } else {
                        setFont(new Font("Arial", Font.PLAIN, 13));
                    }
                }
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                return this;
            }
        });

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(30, 140, 1000, 430);
        sp.setBorder(BorderFactory.createLineBorder(GOLD, 2));
        add(sp);

        // =============================================
        // ACTION LISTENERS — same as before
        // =============================================
        btnOpen.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(null, "Please Select Booking");
                    return;
                }
                int bookingId = Integer.parseInt(model.getValueAt(row, 0).toString());
                new InvoiceViewFrame(bookingId);
            }
        });

        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadTable(txtSearch.getText().trim());
            }
        });

        // Real-time search
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                loadTable(txtSearch.getText().trim());
            }
        });

        loadTable("");
    }

    private JButton makeButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        return btn;
    }

    private void loadTable(String bookingId) {
        model.setRowCount(0);
        Vector<Vector<Object>> data = controller.searchBookings(bookingId);
        for (Vector<Object> row : data) {
            model.addRow(row);
        }
    }

    public void refreshData() {
        txtSearch.setText("");
        loadTable("");
    }
}