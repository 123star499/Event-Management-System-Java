package view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.JComboBox;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import controller.BookingController;
import dao.BookingDAO;

public class BookingPanel extends JPanel {

    private static final Color DARK_BLUE  = new Color(13, 31, 69);
    private static final Color GOLD       = new Color(212, 175, 55);
    private static final Color WHITE      = Color.WHITE;
    private static final Color LIGHT_GREY = new Color(245, 245, 250);
    private static final Color GREEN      = new Color(34, 139, 34);
    private static final Color RED        = new Color(180, 30, 30);
    private static final Color BLUE_BTN   = new Color(30, 90, 180);

    private JComboBox<String> cmbCustomer;
    private JComboBox<String> cmbEvent;
    private JTextField txtBookingDate;
    private JTextField txtStartDate;
    private JTextField txtEndDate;
    private JTextField txtGuestCount;
    private JTextField txtTotalAmount;

    private JButton btnSave;
    private JButton btnUpdate;
    private JButton btnDelete;

    private JTable table;
    private DefaultTableModel tableModel;
    private JPanel servicePanel;
    private int selectedBookingId = -1;
    private Vector<JCheckBox> serviceCheckBoxes = new Vector<>();

    private JTextField txtCustomerSearch;
    private JTextField txtTableSearch;
    private TableRowSorter<DefaultTableModel> sorter;

    private BookingController controller = new BookingController();

    private boolean isValidDate(String dateStr) {
        try { java.sql.Date.valueOf(dateStr); return true; }
        catch (IllegalArgumentException e) { return false; }
    }

    private boolean isValidInteger(String val) {
        try { Integer.parseInt(val); return true; }
        catch (NumberFormatException e) { return false; }
    }

    public BookingPanel() {
        System.out.println("BookingPanel Loaded");
        setLayout(null);
        setBackground(LIGHT_GREY);

        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font fieldFont = new Font("Arial", Font.PLAIN, 14);

        
        JLabel lblTitle = new JLabel("Booking Management");
        lblTitle.setBounds(0, 0, 1100, 45);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(WHITE);
        lblTitle.setOpaque(true);
        lblTitle.setBackground(DARK_BLUE);
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        add(lblTitle);

        
        JPanel formCard = new JPanel();
        formCard.setLayout(null);
        formCard.setBounds(30, 55, 480, 290);
        formCard.setBackground(WHITE);
        formCard.setBorder(BorderFactory.createLineBorder(GOLD, 2));
        add(formCard);

        // Customer
        JLabel lblCustomer = new JLabel("Customer");
        lblCustomer.setBounds(15, 15, 150, 28);
        lblCustomer.setFont(labelFont);
        lblCustomer.setForeground(DARK_BLUE);
        cmbCustomer = new JComboBox<>();
        cmbCustomer.setBounds(175, 15, 285, 30);
        cmbCustomer.setFont(fieldFont);
        cmbCustomer.setBackground(WHITE);
        cmbCustomer.setBorder(BorderFactory.createLineBorder(GOLD, 1));
        formCard.add(lblCustomer); formCard.add(cmbCustomer);

        // Event
        JLabel lblEvent = new JLabel("Event");
        lblEvent.setBounds(15, 58, 150, 28);
        lblEvent.setFont(labelFont);
        lblEvent.setForeground(DARK_BLUE);
        cmbEvent = new JComboBox<>();
        cmbEvent.setBounds(175, 58, 285, 30);
        cmbEvent.setFont(fieldFont);
        cmbEvent.setBackground(WHITE);
        cmbEvent.setBorder(BorderFactory.createLineBorder(GOLD, 1));
        formCard.add(lblEvent); formCard.add(cmbEvent);

        // Booking Date
        JLabel lblBookingDate = new JLabel("Booking Date");
        lblBookingDate.setBounds(15, 101, 150, 28);
        lblBookingDate.setFont(labelFont);
        lblBookingDate.setForeground(DARK_BLUE);
        txtBookingDate = new JTextField();
        txtBookingDate.setBounds(175, 101, 285, 30);
        txtBookingDate.setFont(fieldFont);
        txtBookingDate.setEditable(false);
        txtBookingDate.setBackground(new Color(240, 240, 240));
        txtBookingDate.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        formCard.add(lblBookingDate); formCard.add(txtBookingDate);

        // Start Date
        JLabel lblStartDate = new JLabel("Start Date");
        lblStartDate.setBounds(15, 144, 150, 28);
        lblStartDate.setFont(labelFont);
        lblStartDate.setForeground(DARK_BLUE);
        txtStartDate = new JTextField();
        txtStartDate.setBounds(175, 144, 285, 30);
        txtStartDate.setFont(fieldFont);
        txtStartDate.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        formCard.add(lblStartDate); formCard.add(txtStartDate);

        // End Date
        JLabel lblEndDate = new JLabel("End Date");
        lblEndDate.setBounds(15, 187, 150, 28);
        lblEndDate.setFont(labelFont);
        lblEndDate.setForeground(DARK_BLUE);
        txtEndDate = new JTextField();
        txtEndDate.setBounds(175, 187, 285, 30);
        txtEndDate.setFont(fieldFont);
        txtEndDate.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        formCard.add(lblEndDate); formCard.add(txtEndDate);

        JLabel lblGuestCount = new JLabel("Guest Count");
        lblGuestCount.setBounds(15, 230, 150, 28);
        lblGuestCount.setFont(labelFont);
        lblGuestCount.setForeground(DARK_BLUE);
        txtGuestCount = new JTextField();
        txtGuestCount.setBounds(175, 230, 285, 30);
        txtGuestCount.setFont(fieldFont);
        txtGuestCount.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        formCard.add(lblGuestCount); formCard.add(txtGuestCount);

        
        JPanel rightCard = new JPanel();
        rightCard.setLayout(null);
        rightCard.setBounds(525, 55, 420, 290);
        rightCard.setBackground(WHITE);
        rightCard.setBorder(BorderFactory.createLineBorder(GOLD, 2));
        add(rightCard);

        btnSave   = makeButton("Save",   GREEN);
        btnUpdate = makeButton("Update", BLUE_BTN);
        btnDelete = makeButton("Delete", RED);
        btnSave.setBounds(15, 15, 120, 35);
        btnUpdate.setBounds(150, 15, 120, 35);
        btnDelete.setBounds(285, 15, 120, 35);
        rightCard.add(btnSave);
        rightCard.add(btnUpdate);
        rightCard.add(btnDelete);

        JLabel lblTotalAmount = new JLabel("Total Amount (incl. GST)");
        lblTotalAmount.setBounds(15, 65, 200, 28);
        lblTotalAmount.setFont(labelFont);
        lblTotalAmount.setForeground(DARK_BLUE);
        txtTotalAmount = new JTextField();
        txtTotalAmount.setBounds(220, 65, 180, 30);
        txtTotalAmount.setFont(new Font("Arial", Font.BOLD, 14));
        txtTotalAmount.setEditable(false);
        txtTotalAmount.setBackground(new Color(235, 245, 255));
        txtTotalAmount.setForeground(DARK_BLUE);
        txtTotalAmount.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        rightCard.add(lblTotalAmount);
        rightCard.add(txtTotalAmount);


        JLabel lblServices = new JLabel("Services");
        lblServices.setBounds(15, 108, 150, 28);
        lblServices.setFont(labelFont);
        lblServices.setForeground(DARK_BLUE);
        rightCard.add(lblServices);

        
        servicePanel = new JPanel();
        servicePanel.setLayout(new javax.swing.BoxLayout(servicePanel, javax.swing.BoxLayout.Y_AXIS));
        servicePanel.setBackground(new Color(250, 250, 255));

        JScrollPane serviceScrollPane = new JScrollPane(servicePanel);
        serviceScrollPane.setBounds(15, 140, 390, 135);
        serviceScrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 220), 1));
        serviceScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        serviceScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        rightCard.add(serviceScrollPane);
        
        JPanel customerSearchCard = new JPanel();
        customerSearchCard.setLayout(null);
        customerSearchCard.setBounds(30, 355, 480, 45);
        customerSearchCard.setBackground(WHITE);
        customerSearchCard.setBorder(BorderFactory.createLineBorder(GOLD, 1));
        add(customerSearchCard);

        JLabel lblCustomerSearch = new JLabel("Search Customer:");
        lblCustomerSearch.setBounds(10, 8, 140, 28);
        lblCustomerSearch.setFont(new Font("Arial", Font.BOLD, 12));
        lblCustomerSearch.setForeground(DARK_BLUE);
        customerSearchCard.add(lblCustomerSearch);

        txtCustomerSearch = new JTextField();
        txtCustomerSearch.setBounds(155, 8, 175, 28);
        txtCustomerSearch.setFont(new Font("Arial", Font.PLAIN, 12));
        txtCustomerSearch.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)));
        customerSearchCard.add(txtCustomerSearch);

        JButton btnCustomerSearch = makeSmallButton("Find", BLUE_BTN);
        btnCustomerSearch.setBounds(338, 8, 65, 28);
        customerSearchCard.add(btnCustomerSearch);

        JButton btnCustomerSearchClear = makeSmallButton("Clear", new Color(120, 120, 120));
        btnCustomerSearchClear.setBounds(408, 8, 65, 28);
        customerSearchCard.add(btnCustomerSearchClear);

        
        JPanel tableSearchCard = new JPanel();
        tableSearchCard.setLayout(null);
        tableSearchCard.setBounds(30, 408, 480, 45);
        tableSearchCard.setBackground(WHITE);
        tableSearchCard.setBorder(BorderFactory.createLineBorder(GOLD, 1));
        add(tableSearchCard);

        JLabel lblTableSearch = new JLabel("Search in Table:");
        lblTableSearch.setBounds(10, 8, 140, 28);
        lblTableSearch.setFont(new Font("Arial", Font.BOLD, 12));
        lblTableSearch.setForeground(DARK_BLUE);
        tableSearchCard.add(lblTableSearch);

        txtTableSearch = new JTextField();
        txtTableSearch.setBounds(155, 8, 175, 28);
        txtTableSearch.setFont(new Font("Arial", Font.PLAIN, 12));
        txtTableSearch.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)));
        tableSearchCard.add(txtTableSearch);

        JButton btnTableSearch = makeSmallButton("Find", BLUE_BTN);
        btnTableSearch.setBounds(338, 8, 65, 28);
        tableSearchCard.add(btnTableSearch);

        JButton btnTableSearchClear = makeSmallButton("Clear", new Color(120, 120, 120));
        btnTableSearchClear.setBounds(408, 8, 65, 28);
        tableSearchCard.add(btnTableSearchClear);

        
        Vector<String> columns = new Vector<>();
        columns.add("ID"); columns.add("Customer"); columns.add("Event");
        columns.add("Booking Date"); columns.add("Start Date");
        columns.add("End Date"); columns.add("Guest Count");
        columns.add("Total Amount");

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(28);
        table.setGridColor(new Color(220, 220, 220));
        table.setSelectionBackground(GOLD);
        table.setSelectionForeground(DARK_BLUE);
        table.setBackground(WHITE);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 13));
        header.setBackground(DARK_BLUE);
        header.setForeground(GOLD);
        header.setPreferredSize(new java.awt.Dimension(0, 35));

        // Alternating row colors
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
                }
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                return this;
            }
        });

        sorter = new TableRowSorter<DefaultTableModel>(tableModel);
        table.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 462, 1000, 220);
        scrollPane.setBorder(BorderFactory.createLineBorder(GOLD, 2));
        add(scrollPane);

        
        txtStartDate.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '-') e.consume();
            }
        });

        txtEndDate.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '-') e.consume();
            }
        });

        txtGuestCount.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (!Character.isDigit(e.getKeyChar())) e.consume();
            }
        });

        txtStartDate.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                String val = txtStartDate.getText().trim();
                if (val.isEmpty()) return;
                if (!isValidDate(val)) {
                    JOptionPane.showMessageDialog(null, "Start Date format should be yyyy-MM-dd");
                    txtStartDate.requestFocus(); return;
                }
                java.sql.Date bookingDate = java.sql.Date.valueOf(txtBookingDate.getText());
                java.util.Calendar cal = java.util.Calendar.getInstance();
                cal.setTime(bookingDate);
                cal.add(java.util.Calendar.DAY_OF_MONTH, 2);
                java.sql.Date minStart = new java.sql.Date(cal.getTimeInMillis());
                if (java.sql.Date.valueOf(val).before(minStart)) {
                    JOptionPane.showMessageDialog(null,
                        "Start Date must be at least 2 days after Booking Date");
                    txtStartDate.setText(""); txtStartDate.requestFocus(); return;
                }
                java.util.Calendar endCal = java.util.Calendar.getInstance();
                endCal.setTime(java.sql.Date.valueOf(val));
                endCal.add(java.util.Calendar.DAY_OF_MONTH, 1);
                txtEndDate.setText(new java.sql.Date(endCal.getTimeInMillis()).toString());
                calculateTotalAmount();
            }
        });

        txtEndDate.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                String val = txtEndDate.getText().trim();
                if (val.isEmpty()) return;
                if (!isValidDate(val)) {
                    JOptionPane.showMessageDialog(null, "End Date format should be yyyy-MM-dd");
                    txtEndDate.requestFocus(); return;
                }
                if (!txtStartDate.getText().trim().isEmpty()
                        && isValidDate(txtStartDate.getText().trim())) {
                    java.sql.Date startDate = java.sql.Date.valueOf(
                        txtStartDate.getText().trim());
                    if (java.sql.Date.valueOf(val).before(startDate)) {
                        JOptionPane.showMessageDialog(null,
                            "End Date cannot be before Start Date");
                        txtEndDate.setText(""); txtEndDate.requestFocus(); return;
                    }
                }
                calculateTotalAmount();
            }
        });

        
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Vector<Integer> serviceIds = getSelectedServiceIds();
                String result = controller.addBooking(
                    (String) cmbCustomer.getSelectedItem(),
                    (String) cmbEvent.getSelectedItem(),
                    txtBookingDate.getText(),
                    txtStartDate.getText(),
                    txtEndDate.getText(),
                    txtGuestCount.getText().trim(),
                    getTotalAmount(),
                    serviceIds
                );
                if (result.equals("SUCCESS")) {
                    JOptionPane.showMessageDialog(null, "Booking Saved Successfully");
                    loadBookingData();
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(null, result);
                }
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    int modelRow = table.convertRowIndexToModel(row);
                    java.sql.Date originalStartDate = java.sql.Date.valueOf(
                        tableModel.getValueAt(modelRow, 4).toString());
                    java.sql.Date today = java.sql.Date.valueOf(
                        java.time.LocalDate.now().toString());
                    if (today.compareTo(originalStartDate) >= 0) {
                        JOptionPane.showMessageDialog(null,
                            "This Event has already started or completed. You cannot update it now.");
                        return;
                    }
                }
                Vector<Integer> serviceIds = getSelectedServiceIds();
                String result = controller.updateBooking(
                    selectedBookingId,
                    (String) cmbCustomer.getSelectedItem(),
                    (String) cmbEvent.getSelectedItem(),
                    txtBookingDate.getText(),
                    txtStartDate.getText(),
                    txtEndDate.getText(),
                    txtGuestCount.getText().trim(),
                    getTotalAmount(),
                    serviceIds
                );
                if (result.equals("SUCCESS")) {
                    JOptionPane.showMessageDialog(null, "Booking Updated Successfully");
                    loadBookingData();
                    clearFields();
                    selectedBookingId = -1;
                } else {
                    JOptionPane.showMessageDialog(null, result);
                }
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String startDateStr = "";
                int row = table.getSelectedRow();
                if (row >= 0) {
                    int modelRow = table.convertRowIndexToModel(row);
                    startDateStr = tableModel.getValueAt(modelRow, 4).toString();
                }
                String result = controller.deleteBooking(selectedBookingId, startDateStr);
                if (result.equals("SUCCESS")) {
                    int choice = JOptionPane.showConfirmDialog(null,
                        "Delete This Booking?", "Confirm", JOptionPane.YES_NO_OPTION);
                    if (choice == JOptionPane.YES_OPTION) {
                        JOptionPane.showMessageDialog(null, "Booking Deleted Successfully");
                        loadBookingData();
                        clearFields();
                        selectedBookingId = -1;
                    }
                } else {
                    JOptionPane.showMessageDialog(null, result);
                }
            }
        });

        cmbCustomer.addItem("Select Customer ID");
        cmbEvent.addItem("Select Event ID");
        for (String c : controller.getCustomerList()) cmbCustomer.addItem(c);
        for (String ev : controller.getEventList()) cmbEvent.addItem(ev);

        cmbEvent.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadServicesByEvent();
                calculateTotalAmount();
            }
        });

        table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int row = table.getSelectedRow();
                    if (row >= 0) {
                        int modelRow = table.convertRowIndexToModel(row);
                        selectedBookingId = Integer.parseInt(
                            tableModel.getValueAt(modelRow, 0).toString());
                        cmbCustomer.setSelectedItem(
                            tableModel.getValueAt(modelRow, 1).toString());
                        cmbEvent.setSelectedItem(
                            tableModel.getValueAt(modelRow, 2).toString());
                        loadServicesByEvent();
                        loadSelectedServices(selectedBookingId);
                        txtBookingDate.setText(
                            tableModel.getValueAt(modelRow, 3).toString());
                        txtStartDate.setText(
                            tableModel.getValueAt(modelRow, 4).toString());
                        txtEndDate.setText(
                            tableModel.getValueAt(modelRow, 5).toString());
                        txtGuestCount.setText(
                            tableModel.getValueAt(modelRow, 6).toString());
                        txtTotalAmount.setText(
                            tableModel.getValueAt(modelRow, 7).toString());
                    }
                }
            }
        });

        btnTableSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String searchText = txtTableSearch.getText().trim();
                if (searchText.isEmpty()) sorter.setRowFilter(null);
                else sorter.setRowFilter(RowFilter.regexFilter("(?i)" + searchText, 1));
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
                String s = txtTableSearch.getText().trim();
                if (s.isEmpty()) sorter.setRowFilter(null);
                else sorter.setRowFilter(RowFilter.regexFilter("(?i)" + s, 1));
            }
        });

        btnCustomerSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String searchText = txtCustomerSearch.getText().trim();
                if (searchText.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter customer name to search");
                    return;
                }
                boolean found = false;
                for (int i = 0; i < cmbCustomer.getItemCount(); i++) {
                    if (cmbCustomer.getItemAt(i).toLowerCase()
                            .contains(searchText.toLowerCase())) {
                        cmbCustomer.setSelectedIndex(i);
                        found = true; break;
                    }
                }
                if (!found) JOptionPane.showMessageDialog(null,
                    "Customer not found: " + searchText);
            }
        });

        btnCustomerSearchClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtCustomerSearch.setText("");
                cmbCustomer.setSelectedIndex(0);
            }
        });

        txtCustomerSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String s = txtCustomerSearch.getText().trim();
                if (s.isEmpty()) { cmbCustomer.setSelectedIndex(0); return; }
                for (int i = 0; i < cmbCustomer.getItemCount(); i++) {
                    if (cmbCustomer.getItemAt(i).toLowerCase().contains(s.toLowerCase())) {
                        cmbCustomer.setSelectedIndex(i); break;
                    }
                }
            }
        });

        txtGuestCount.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                calculateTotalAmount();
            }
        });

        loadBookingData();
        txtBookingDate.setText(java.time.LocalDate.now().toString());
        checkEmptyDropdownState();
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

    private Vector<Integer> getSelectedServiceIds() {
        Vector<Integer> serviceIds = new Vector<>();
        for (JCheckBox chk : serviceCheckBoxes) {
            if (chk.isSelected()) {
                serviceIds.add(Integer.parseInt(chk.getText().split(" - ")[0]));
            }
        }
        return serviceIds;
    }

    private double getTotalAmount() {
        try { return Double.parseDouble(txtTotalAmount.getText()); }
        catch (Exception e) { return 0; }
    }

    private void checkEmptyDropdownState() {
        boolean hasData = cmbCustomer.getItemCount() > 1
                && cmbEvent.getItemCount() > 1;
        btnSave.setEnabled(hasData);
        btnUpdate.setEnabled(hasData);
        btnDelete.setEnabled(hasData);
    }

    private void loadServicesByEvent() {
        servicePanel.removeAll();
        serviceCheckBoxes.clear();
        if (cmbEvent.getSelectedItem() == null
                || cmbEvent.getSelectedItem().equals("Select Event ID")) {
            servicePanel.revalidate();
            servicePanel.repaint();
            return;
        }
        int eventId = Integer.parseInt(
            cmbEvent.getSelectedItem().toString().split(" - ")[0]);
        Vector<String> services = controller.getServicesByEvent(eventId);
        for (String service : services) {
            JCheckBox chk = new JCheckBox(service);
            
            chk.setMaximumSize(new java.awt.Dimension(370, 28));
            chk.setFont(new Font("Arial", Font.PLAIN, 13));
            chk.setBackground(new Color(250, 250, 255));
            chk.setForeground(DARK_BLUE);
            servicePanel.add(chk);
            serviceCheckBoxes.add(chk);
            chk.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    calculateTotalAmount();
                }
            });
        }
        servicePanel.revalidate();
        servicePanel.repaint();
    }
    // =============================================

    private void calculateTotalAmount() {
        try {
            if (cmbEvent.getSelectedItem() == null
                    || cmbEvent.getSelectedItem().equals("Select Event ID")) {
                txtTotalAmount.setText(""); return;
            }
            if (txtStartDate.getText().trim().isEmpty()
                    || txtEndDate.getText().trim().isEmpty()) return;
            if (!isValidDate(txtStartDate.getText().trim())
                    || !isValidDate(txtEndDate.getText().trim())) return;

            int eventId = Integer.parseInt(
                cmbEvent.getSelectedItem().toString().split(" - ")[0]);
            double eventAmount = controller.getEventAmount(eventId);
            java.sql.Date startDate = java.sql.Date.valueOf(txtStartDate.getText());
            java.sql.Date endDate = java.sql.Date.valueOf(txtEndDate.getText());
            int days = (int)((endDate.getTime() - startDate.getTime())
                / (1000 * 60 * 60 * 24)) + 1;
            double total = eventAmount * days;

            int guestCount = 0;
            try { guestCount = Integer.parseInt(txtGuestCount.getText()); }
            catch (Exception ex) {}

            for (JCheckBox chk : serviceCheckBoxes) {
                if (chk.isSelected()) {
                    int serviceId = Integer.parseInt(chk.getText().split(" - ")[0]);
                    double amount = controller.getServiceAmount(serviceId);
                    String serviceName = chk.getText().split(" - ")[2];
                    if (serviceName.toLowerCase().contains("catering")) {
                        total += amount * guestCount * days;
                    } else {
                        total += amount * days;
                    }
                }
            }
            // GST Calculation (18%)
            double gst = total * 0.18;
            double grandTotal = total + gst;
            txtTotalAmount.setText(String.format("%.2f", grandTotal));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clearFields() {
        txtBookingDate.setText(java.time.LocalDate.now().toString());
        txtStartDate.setText("");
        txtEndDate.setText("");
        txtGuestCount.setText("");
        txtTotalAmount.setText("");
        if (cmbCustomer.getItemCount() > 0) cmbCustomer.setSelectedIndex(0);
        if (cmbEvent.getItemCount() > 0) cmbEvent.setSelectedIndex(0);
        for (JCheckBox chk : serviceCheckBoxes) chk.setSelected(false);
    }

    private void loadBookingData() {
        if (tableModel == null) return;
        tableModel.setRowCount(0);
        for (Vector<Object> row : controller.getAllBookings()) {
            tableModel.addRow(row);
        }
    }

    private void loadSelectedServices(int bookingId) {
        Vector<Integer> serviceIds = controller.getBookingServices(bookingId);
        for (JCheckBox chk : serviceCheckBoxes) {
            chk.setSelected(false);
            int serviceId = Integer.parseInt(chk.getText().split(" - ")[0]);
            if (serviceIds.contains(serviceId)) chk.setSelected(true);
        }
    }

    public void refreshData() {
        cmbCustomer.removeAllItems();
        cmbCustomer.addItem("Select Customer ID");
        BookingDAO dao = new BookingDAO();
        Vector<String> customers = dao.getCustomerList();
        for (String customer : customers) cmbCustomer.addItem(customer);
        cmbEvent.removeAllItems();
        cmbEvent.addItem("Select Event ID");
        Vector<String> events = dao.getEventList();
        for (String event : events) cmbEvent.addItem(event);
        loadBookingData();
        checkEmptyDropdownState();
    }
}