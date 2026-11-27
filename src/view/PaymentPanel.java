package view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import controller.PaymentController;
import model.Payment;

public class PaymentPanel extends JPanel {

    private static final Color DARK_BLUE  = new Color(13, 31, 69);
    private static final Color GOLD       = new Color(212, 175, 55);
    private static final Color WHITE      = Color.WHITE;
    private static final Color LIGHT_GREY = new Color(245, 245, 250);
    private static final Color GREEN      = new Color(34, 139, 34);
    private static final Color RED        = new Color(180, 30, 30);
    private static final Color BLUE_BTN   = new Color(30, 90, 180);
    private static final Color LIGHT_BLUE = new Color(235, 245, 255);

    private JComboBox<String> cmbBooking;
    private JComboBox<String> cmbPaymentMode;
    private JTextField txtPaymentDate;
    private JTextField txtAmount;
    private JTextField txtTotalAmount;
    private JTextField txtPaidAmount;
    private JTextField txtRemainingAmount;
    private JButton btnSave;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JTable paymentTable;
    private DefaultTableModel tableModel;
    private int selectedPaymentId = -1;

    private JTextField txtBookingSearch;
    private JTextField txtTableSearch;
    private TableRowSorter<DefaultTableModel> sorter;

    private PaymentController controller = new PaymentController();

    public PaymentPanel() {
        System.out.println("PaymentPanel Loaded");
        setLayout(null);
        setBackground(LIGHT_GREY);

        // =============================================
        // TITLE
        // =============================================
        JLabel lblTitle = new JLabel("Payment Management");
        lblTitle.setBounds(0, 0, 1100, 45);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(WHITE);
        lblTitle.setOpaque(true);
        lblTitle.setBackground(DARK_BLUE);
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        add(lblTitle);

        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font fieldFont = new Font("Arial", Font.PLAIN, 14);

        // =============================================
        // LEFT FORM CARD — Booking + Date + Amount + Mode
        // =============================================
        JPanel formCard = new JPanel();
        formCard.setLayout(null);
        formCard.setBounds(30, 55, 470, 210);
        formCard.setBackground(WHITE);
        formCard.setBorder(BorderFactory.createLineBorder(GOLD, 2));
        add(formCard);

        // Booking
        JLabel lblBooking = new JLabel("Booking");
        lblBooking.setBounds(15, 15, 130, 28);
        lblBooking.setFont(labelFont);
        lblBooking.setForeground(DARK_BLUE);
        cmbBooking = new JComboBox<>();
        cmbBooking.setBounds(155, 15, 295, 30);
        cmbBooking.setFont(fieldFont);
        cmbBooking.setBackground(WHITE);
        cmbBooking.setBorder(BorderFactory.createLineBorder(GOLD, 1));
        formCard.add(lblBooking); formCard.add(cmbBooking);

        // Payment Date
        JLabel lblPaymentDate = new JLabel("Payment Date");
        lblPaymentDate.setBounds(15, 60, 130, 28);
        lblPaymentDate.setFont(labelFont);
        lblPaymentDate.setForeground(DARK_BLUE);
        txtPaymentDate = new JTextField(java.time.LocalDate.now().toString());
        txtPaymentDate.setBounds(155, 60, 295, 30);
        txtPaymentDate.setFont(fieldFont);
        txtPaymentDate.setEditable(false);
        txtPaymentDate.setBackground(new Color(240, 240, 240));
        txtPaymentDate.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        formCard.add(lblPaymentDate); formCard.add(txtPaymentDate);

        // Amount
        JLabel lblAmount = new JLabel("Amount");
        lblAmount.setBounds(15, 105, 130, 28);
        lblAmount.setFont(labelFont);
        lblAmount.setForeground(DARK_BLUE);
        txtAmount = new JTextField();
        txtAmount.setBounds(155, 105, 295, 30);
        txtAmount.setFont(fieldFont);
        txtAmount.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        txtAmount.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char ch = e.getKeyChar();
                String currentText = txtAmount.getText();
                if (currentText.length() >= 10) { e.consume(); return; }
                if (!Character.isDigit(ch) && ch != '.') { e.consume(); }
                if (ch == '.' && currentText.contains(".")) { e.consume(); }
            }
        });
        formCard.add(lblAmount); formCard.add(txtAmount);

        // Payment Mode
        JLabel lblMode = new JLabel("Payment Mode");
        lblMode.setBounds(15, 155, 130, 28);
        lblMode.setFont(labelFont);
        lblMode.setForeground(DARK_BLUE);
        cmbPaymentMode = new JComboBox<>(
            new String[]{"Cash", "Card", "UPI", "Bank Transfer", "Cheque"});
        cmbPaymentMode.setBounds(155, 155, 295, 30);
        cmbPaymentMode.setFont(fieldFont);
        cmbPaymentMode.setBackground(WHITE);
        cmbPaymentMode.setBorder(BorderFactory.createLineBorder(GOLD, 1));
        formCard.add(lblMode); formCard.add(cmbPaymentMode);

        // =============================================
        // RIGHT SUMMARY CARD — Total, Paid, Remaining
        // =============================================
        JPanel summaryCard = new JPanel();
        summaryCard.setLayout(null);
        summaryCard.setBounds(520, 55, 400, 210);
        summaryCard.setBackground(WHITE);
        summaryCard.setBorder(BorderFactory.createLineBorder(GOLD, 2));
        add(summaryCard);

        JLabel lblSummaryTitle = new JLabel("Payment Summary");
        lblSummaryTitle.setBounds(0, 0, 400, 32);
        lblSummaryTitle.setFont(new Font("Arial", Font.BOLD, 14));
        lblSummaryTitle.setForeground(GOLD);
        lblSummaryTitle.setOpaque(true);
        lblSummaryTitle.setBackground(DARK_BLUE);
        lblSummaryTitle.setHorizontalAlignment(JLabel.CENTER);
        summaryCard.add(lblSummaryTitle);

        // Total Amount
        JLabel lblTotal = new JLabel("Total Amount");
        lblTotal.setBounds(15, 45, 150, 28);
        lblTotal.setFont(labelFont);
        lblTotal.setForeground(DARK_BLUE);
        txtTotalAmount = new JTextField("0.0");
        txtTotalAmount.setBounds(175, 45, 200, 30);
        txtTotalAmount.setFont(fieldFont);
        txtTotalAmount.setEditable(false);
        txtTotalAmount.setBackground(LIGHT_BLUE);
        txtTotalAmount.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        summaryCard.add(lblTotal); summaryCard.add(txtTotalAmount);

        // Paid Amount
        JLabel lblPaid = new JLabel("Total Paid");
        lblPaid.setBounds(15, 95, 150, 28);
        lblPaid.setFont(labelFont);
        lblPaid.setForeground(DARK_BLUE);
        txtPaidAmount = new JTextField("0.0");
        txtPaidAmount.setBounds(175, 95, 200, 30);
        txtPaidAmount.setFont(fieldFont);
        txtPaidAmount.setEditable(false);
        txtPaidAmount.setBackground(new Color(235, 255, 235));
        txtPaidAmount.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(34, 139, 34), 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        summaryCard.add(lblPaid); summaryCard.add(txtPaidAmount);

        // Remaining Amount
        JLabel lblRemaining = new JLabel("Remaining");
        lblRemaining.setBounds(15, 145, 150, 28);
        lblRemaining.setFont(labelFont);
        lblRemaining.setForeground(DARK_BLUE);
        txtRemainingAmount = new JTextField("0.0");
        txtRemainingAmount.setBounds(175, 145, 200, 30);
        txtRemainingAmount.setFont(fieldFont);
        txtRemainingAmount.setEditable(false);
        txtRemainingAmount.setBackground(new Color(255, 240, 240));
        txtRemainingAmount.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(RED, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        summaryCard.add(lblRemaining); summaryCard.add(txtRemainingAmount);

        // =============================================
        // BUTTONS
        // =============================================
        btnSave   = makeButton("Save",   GREEN);
        btnUpdate = makeButton("Update", BLUE_BTN);
        btnDelete = makeButton("Delete", RED);

        btnSave.setBounds(30, 278, 130, 38);
        btnUpdate.setBounds(175, 278, 130, 38);
        btnDelete.setBounds(320, 278, 130, 38);

        add(btnSave); add(btnUpdate); add(btnDelete);

        // =============================================
        // BOOKING SEARCH CARD
        // =============================================
        JPanel bookingSearchCard = new JPanel();
        bookingSearchCard.setLayout(null);
        bookingSearchCard.setBounds(30, 328, 470, 45);
        bookingSearchCard.setBackground(WHITE);
        bookingSearchCard.setBorder(BorderFactory.createLineBorder(GOLD, 1));
        add(bookingSearchCard);

        JLabel lblBookingSearch = new JLabel("Search Booking:");
        lblBookingSearch.setBounds(10, 8, 130, 28);
        lblBookingSearch.setFont(new Font("Arial", Font.BOLD, 12));
        lblBookingSearch.setForeground(DARK_BLUE);
        bookingSearchCard.add(lblBookingSearch);

        txtBookingSearch = new JTextField();
        txtBookingSearch.setBounds(145, 8, 170, 28);
        txtBookingSearch.setFont(new Font("Arial", Font.PLAIN, 12));
        txtBookingSearch.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)));
        bookingSearchCard.add(txtBookingSearch);

        JButton btnBookingSearch = makeSmallButton("Find", BLUE_BTN);
        btnBookingSearch.setBounds(323, 8, 65, 28);
        bookingSearchCard.add(btnBookingSearch);

        JButton btnBookingSearchClear = makeSmallButton("Clear", new Color(120, 120, 120));
        btnBookingSearchClear.setBounds(395, 8, 65, 28);
        bookingSearchCard.add(btnBookingSearchClear);

        // =============================================
        // TABLE SEARCH CARD
        // =============================================
        JPanel tableSearchCard = new JPanel();
        tableSearchCard.setLayout(null);
        tableSearchCard.setBounds(30, 382, 470, 45);
        tableSearchCard.setBackground(WHITE);
        tableSearchCard.setBorder(BorderFactory.createLineBorder(GOLD, 1));
        add(tableSearchCard);

        JLabel lblTableSearch = new JLabel("Search in Table:");
        lblTableSearch.setBounds(10, 8, 130, 28);
        lblTableSearch.setFont(new Font("Arial", Font.BOLD, 12));
        lblTableSearch.setForeground(DARK_BLUE);
        tableSearchCard.add(lblTableSearch);

        txtTableSearch = new JTextField();
        txtTableSearch.setBounds(145, 8, 170, 28);
        txtTableSearch.setFont(new Font("Arial", Font.PLAIN, 12));
        txtTableSearch.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)));
        tableSearchCard.add(txtTableSearch);

        JButton btnTableSearch = makeSmallButton("Find", BLUE_BTN);
        btnTableSearch.setBounds(323, 8, 65, 28);
        tableSearchCard.add(btnTableSearch);

        JButton btnTableSearchClear = makeSmallButton("Clear", new Color(120, 120, 120));
        btnTableSearchClear.setBounds(395, 8, 65, 28);
        tableSearchCard.add(btnTableSearchClear);

        // =============================================
        // TABLE
        // =============================================
        String[] columns = {"ID", "Booking ID", "Customer Name", "Date", "Amount", "Mode"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        paymentTable = new JTable(tableModel);
        paymentTable.setFont(new Font("Arial", Font.PLAIN, 13));
        paymentTable.setRowHeight(28);
        paymentTable.setGridColor(new Color(220, 220, 220));
        paymentTable.setSelectionBackground(GOLD);
        paymentTable.setSelectionForeground(DARK_BLUE);
        paymentTable.setBackground(WHITE);

        JTableHeader header = paymentTable.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 13));
        header.setBackground(DARK_BLUE);
        header.setForeground(GOLD);
        header.setPreferredSize(new java.awt.Dimension(0, 35));

        // Alternating row colors
        paymentTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(
                    JTable t, Object value, boolean isSelected,
                    boolean hasFocus, int row, int col) {
                super.getTableCellRendererComponent(
                        t, value, isSelected, hasFocus, row, col);
                if (!isSelected) {
                    setBackground(row % 2 == 0 ? WHITE : new Color(240, 245, 255));
                    setForeground(DARK_BLUE);
                }
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                return this;
            }
        });

        sorter = new TableRowSorter<DefaultTableModel>(tableModel);
        paymentTable.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(paymentTable);
        scrollPane.setBounds(30, 437, 1000, 220);
        scrollPane.setBorder(BorderFactory.createLineBorder(GOLD, 2));
        add(scrollPane);

        loadBookingsToCombo();
        loadTableData();

        // =============================================
        // ACTION LISTENERS — same as before
        // =============================================
        cmbBooking.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshFinancialDetails();
            }
        });

        paymentTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = paymentTable.getSelectedRow();
                if (row >= 0) {
                    int modelRow = paymentTable.convertRowIndexToModel(row);
                    selectedPaymentId = (int) tableModel.getValueAt(modelRow, 0);
                    int bookingId = (int) tableModel.getValueAt(modelRow, 1);
                    for (int i = 0; i < cmbBooking.getItemCount(); i++) {
                        if (cmbBooking.getItemAt(i).startsWith(bookingId + " -")) {
                            cmbBooking.setSelectedIndex(i);
                            break;
                        }
                    }
                    txtPaymentDate.setText(tableModel.getValueAt(modelRow, 3).toString());
                    txtAmount.setText(tableModel.getValueAt(modelRow, 4).toString());
                    cmbPaymentMode.setSelectedItem(tableModel.getValueAt(modelRow, 5).toString());
                }
            }
        });

        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double remaining = Double.parseDouble(txtRemainingAmount.getText());
                String result = controller.addPayment(
                    (String) cmbBooking.getSelectedItem(),
                    txtAmount.getText(),
                    txtPaymentDate.getText(),
                    (String) cmbPaymentMode.getSelectedItem(),
                    remaining
                );
                if (result.equals("SUCCESS")) {
                    JOptionPane.showMessageDialog(null, "Saved Successfully!");
                    txtAmount.setText("");
                    loadTableData();
                    refreshFinancialDetails();
                } else {
                    JOptionPane.showMessageDialog(null, result);
                }
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double remaining = Double.parseDouble(txtRemainingAmount.getText());
                double oldAmount = 0.0;
                int row = paymentTable.getSelectedRow();
                if (row >= 0) {
                    int modelRow = paymentTable.convertRowIndexToModel(row);
                    oldAmount = Double.parseDouble(
                        tableModel.getValueAt(modelRow, 4).toString());
                }
                String result = controller.updatePayment(
                    selectedPaymentId,
                    (String) cmbBooking.getSelectedItem(),
                    txtAmount.getText(),
                    txtPaymentDate.getText(),
                    (String) cmbPaymentMode.getSelectedItem(),
                    remaining,
                    oldAmount
                );
                if (result.equals("SUCCESS")) {
                    JOptionPane.showMessageDialog(null, "Updated Successfully!");
                    clearForm();
                    loadTableData();
                    refreshFinancialDetails();
                } else {
                    JOptionPane.showMessageDialog(null, result);
                }
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int confirm = JOptionPane.showConfirmDialog(null,
                    "Are you sure you want to delete this record?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    String result = controller.deletePayment(selectedPaymentId);
                    if (result.equals("SUCCESS")) {
                        JOptionPane.showMessageDialog(null, "Deleted Successfully!");
                        clearForm();
                        loadTableData();
                        refreshFinancialDetails();
                    } else {
                        JOptionPane.showMessageDialog(null, result);
                    }
                }
            }
        });

        btnBookingSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String searchText = txtBookingSearch.getText().trim();
                if (searchText.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter booking ID or customer name to search");
                    return;
                }
                boolean found = false;
                for (int i = 0; i < cmbBooking.getItemCount(); i++) {
                    if (cmbBooking.getItemAt(i).toLowerCase()
                            .contains(searchText.toLowerCase())) {
                        cmbBooking.setSelectedIndex(i);
                        found = true;
                        break;
                    }
                }
                if (!found) JOptionPane.showMessageDialog(null,
                    "Booking not found: " + searchText);
            }
        });

        btnBookingSearchClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtBookingSearch.setText("");
                cmbBooking.setSelectedIndex(0);
            }
        });

        txtBookingSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String searchText = txtBookingSearch.getText().trim();
                if (searchText.isEmpty()) { cmbBooking.setSelectedIndex(0); return; }
                for (int i = 0; i < cmbBooking.getItemCount(); i++) {
                    if (cmbBooking.getItemAt(i).toLowerCase()
                            .contains(searchText.toLowerCase())) {
                        cmbBooking.setSelectedIndex(i);
                        break;
                    }
                }
            }
        });

        btnTableSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String searchText = txtTableSearch.getText().trim();
                if (searchText.isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + searchText));
                }
            }
        });

        btnTableSearchClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtTableSearch.setText("");
                sorter.setRowFilter(null);
            }
        });

        txtTableSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String searchText = txtTableSearch.getText().trim();
                if (searchText.isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + searchText));
                }
            }
        });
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

    private JButton makeSmallButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 11));
        btn.setBackground(bg);
        btn.setForeground(WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        return btn;
    }

    private void loadBookingsToCombo() {
        cmbBooking.removeAllItems();
        cmbBooking.addItem("Select Booking ID");
        Vector<String> bookings = controller.getBookingList();
        for (String booking : bookings) {
            cmbBooking.addItem(booking);
        }
        checkEmptyDropdownState();
    }

    private void checkEmptyDropdownState() {
        boolean hasBookings = cmbBooking.getItemCount() > 1;
        btnSave.setEnabled(hasBookings);
        btnUpdate.setEnabled(hasBookings);
        btnDelete.setEnabled(hasBookings);
    }

    private void loadTableData() {
        tableModel.setRowCount(0);
        Vector<Payment> payments = controller.getAllPayments();
        for (Payment p : payments) {
            Object[] row = {
                p.getPaymentId(),
                p.getBookingId(),
                p.getCustomerName(),
                p.getPaymentDate(),
                p.getAmount(),
                p.getPaymentMode()
            };
            tableModel.addRow(row);
        }
    }

    private void refreshFinancialDetails() {
        String selected = (String) cmbBooking.getSelectedItem();
        if (selected != null && !selected.isEmpty()
                && !selected.equals("Select Booking ID")) {
            try {
                int bookingId = Integer.parseInt(selected.split(" - ")[0]);
                double[] financials = controller.getFinancialDetails(bookingId);
                double total     = financials[0];
                double paid      = financials[1];
                double remaining = total - paid;
                txtTotalAmount.setText(String.valueOf(total));
                txtPaidAmount.setText(String.valueOf(paid));
                txtRemainingAmount.setText(String.valueOf(remaining));
                if (total > 0 && remaining <= 0) {
                    txtAmount.setEditable(false);
                    btnSave.setEnabled(false);
                    txtAmount.setToolTipText("Payment is already completed for this booking.");
                } else {
                    txtAmount.setEditable(true);
                    btnSave.setEnabled(true);
                    txtAmount.setToolTipText(null);
                }
            } catch (Exception ex) {
                System.out.println("Error fetching details: " + ex.getMessage());
            }
        } else {
            txtTotalAmount.setText("0.0");
            txtPaidAmount.setText("0.0");
            txtRemainingAmount.setText("0.0");
            txtAmount.setEditable(true);
            txtAmount.setToolTipText(null);
            checkEmptyDropdownState();
        }
    }

    private void clearForm() {
        txtAmount.setText("");
        if (cmbBooking.getItemCount() > 0) cmbBooking.setSelectedIndex(0);
        cmbPaymentMode.setSelectedIndex(0);
        txtPaymentDate.setText(java.time.LocalDate.now().toString());
        selectedPaymentId = -1;
        paymentTable.clearSelection();
    }

    public void refreshData() {
        loadBookingsToCombo();
        loadTableData();
        refreshFinancialDetails();
    }
}