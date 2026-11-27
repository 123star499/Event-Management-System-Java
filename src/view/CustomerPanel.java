package view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;
import controller.CustomerController;

public class CustomerPanel extends JPanel {

    // Colors - sidebar jaisi theme
    private static final Color DARK_BLUE   = new Color(13, 31, 69);
    private static final Color GOLD        = new Color(212, 175, 55);
    private static final Color WHITE       = Color.WHITE;
    private static final Color LIGHT_GREY  = new Color(245, 245, 250);
    private static final Color GREEN       = new Color(34, 139, 34);
    private static final Color RED         = new Color(180, 30, 30);
    private static final Color BLUE_BTN    = new Color(30, 90, 180);
    private static final Color SEARCH_BTN  = new Color(70, 130, 180);

    private JTextField txtName;
    private JTextField txtAadhar;
    private JTextField txtMobile;
    private JTextField txtEmail;
    private JTextField txtAddress;
    private JTable table;
    private DefaultTableModel tableModel;
    private int selectedCustomerId = 0;

    private JTextField txtSearch;
    private TableRowSorter<DefaultTableModel> sorter;

    private CustomerController controller = new CustomerController();

    public CustomerPanel() {
        System.out.println("CustomerPanel Loaded");
        setLayout(null);
        setBackground(LIGHT_GREY);

        // =============================================
        // TITLE
        // =============================================
        JLabel lblTitle = new JLabel("Customer Management");
        lblTitle.setBounds(0, 0, 1100, 45);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(WHITE);
        lblTitle.setOpaque(true);
        lblTitle.setBackground(DARK_BLUE);
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        add(lblTitle);

        // =============================================
        // FORM CARD - white background box
        // =============================================
        JPanel formCard = new JPanel();
        formCard.setLayout(null);
        formCard.setBounds(30, 55, 620, 290);
        formCard.setBackground(WHITE);
        formCard.setBorder(BorderFactory.createLineBorder(GOLD, 2));
        add(formCard);

        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font fieldFont = new Font("Arial", Font.PLAIN, 14);

        // Customer Name
        JLabel lblName = new JLabel("Customer Name");
        lblName.setBounds(20, 20, 160, 30);
        lblName.setFont(labelFont);
        lblName.setForeground(DARK_BLUE);
        txtName = new JTextField();
        txtName.setBounds(190, 20, 400, 32);
        txtName.setFont(fieldFont);
        txtName.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        formCard.add(lblName); formCard.add(txtName);

        // Aadhar
        JLabel lblAadhar = new JLabel("Aadhar");
        lblAadhar.setBounds(20, 70, 160, 30);
        lblAadhar.setFont(labelFont);
        lblAadhar.setForeground(DARK_BLUE);
        txtAadhar = new JTextField();
        txtAadhar.setBounds(190, 70, 400, 32);
        txtAadhar.setFont(fieldFont);
        txtAadhar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        formCard.add(lblAadhar); formCard.add(txtAadhar);

        // Mobile
        JLabel lblMobile = new JLabel("Mobile");
        lblMobile.setBounds(20, 120, 160, 30);
        lblMobile.setFont(labelFont);
        lblMobile.setForeground(DARK_BLUE);
        txtMobile = new JTextField();
        txtMobile.setBounds(190, 120, 400, 32);
        txtMobile.setFont(fieldFont);
        txtMobile.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        formCard.add(lblMobile); formCard.add(txtMobile);

        // Email
        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(20, 170, 160, 30);
        lblEmail.setFont(labelFont);
        lblEmail.setForeground(DARK_BLUE);
        txtEmail = new JTextField();
        txtEmail.setBounds(190, 170, 400, 32);
        txtEmail.setFont(fieldFont);
        txtEmail.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        formCard.add(lblEmail); formCard.add(txtEmail);

        // Address
        JLabel lblAddress = new JLabel("Address");
        lblAddress.setBounds(20, 220, 160, 30);
        lblAddress.setFont(labelFont);
        lblAddress.setForeground(DARK_BLUE);
        txtAddress = new JTextField();
        txtAddress.setBounds(190, 220, 400, 32);
        txtAddress.setFont(fieldFont);
        txtAddress.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        formCard.add(lblAddress); formCard.add(txtAddress);

        // =============================================
        // BUTTONS
        // =============================================
        JButton btnSave   = makeButton("Save",   GREEN);
        JButton btnUpdate = makeButton("Update", BLUE_BTN);
        JButton btnDelete = makeButton("Delete", RED);

        btnSave.setBounds(30, 360, 130, 38);
        btnUpdate.setBounds(175, 360, 130, 38);
        btnDelete.setBounds(320, 360, 130, 38);

        add(btnSave); add(btnUpdate); add(btnDelete);

        // =============================================
        // SEARCH BAR
        // =============================================
        JPanel searchCard = new JPanel();
        searchCard.setLayout(null);
        searchCard.setBounds(30, 415, 620, 50);
        searchCard.setBackground(WHITE);
        searchCard.setBorder(BorderFactory.createLineBorder(GOLD, 1));
        add(searchCard);

        JLabel lblSearch = new JLabel("Search:");
        lblSearch.setBounds(15, 10, 70, 30);
        lblSearch.setFont(new Font("Arial", Font.BOLD, 13));
        lblSearch.setForeground(DARK_BLUE);
        searchCard.add(lblSearch);

        txtSearch = new JTextField();
        txtSearch.setBounds(85, 10, 350, 30);
        txtSearch.setFont(new Font("Arial", Font.PLAIN, 13));
        txtSearch.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        searchCard.add(txtSearch);

        JButton btnSearch = makeButton("Search", SEARCH_BTN);
        btnSearch.setBounds(445, 8, 80, 32);
        btnSearch.setFont(new Font("Arial", Font.BOLD, 12));
        searchCard.add(btnSearch);

        JButton btnClear = makeButton("Clear", new Color(120, 120, 120));
        btnClear.setBounds(533, 8, 70, 32);
        btnClear.setFont(new Font("Arial", Font.BOLD, 12));
        searchCard.add(btnClear);

        // =============================================
        // TABLE
        // =============================================
        Vector<String> columns = new Vector<>();
        columns.add("ID");
        columns.add("Name");
        columns.add("Aadhar");
        columns.add("Mobile");
        columns.add("Email");
        columns.add("Address");

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(28);
        table.setGridColor(new Color(220, 220, 220));
        table.setSelectionBackground(GOLD);
        table.setSelectionForeground(DARK_BLUE);
        table.setBackground(WHITE);

        // Table header style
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
        scrollPane.setBounds(30, 475, 1000, 200);
        scrollPane.setBorder(BorderFactory.createLineBorder(GOLD, 2));
        add(scrollPane);

        loadCustomerData();

        // =============================================
        // ACTION LISTENERS — same as before
        // =============================================
        table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    int modelRow = table.convertRowIndexToModel(row);
                    selectedCustomerId = Integer.parseInt(
                        tableModel.getValueAt(modelRow, 0).toString());
                    txtName.setText(tableModel.getValueAt(modelRow, 1).toString());
                    txtAadhar.setText(tableModel.getValueAt(modelRow, 2).toString());
                    txtMobile.setText(tableModel.getValueAt(modelRow, 3).toString());
                    txtEmail.setText(tableModel.getValueAt(modelRow, 4).toString());
                    txtAddress.setText(tableModel.getValueAt(modelRow, 5).toString());
                }
            }
        });

        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String searchText = txtSearch.getText().trim();
                if (searchText.isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + searchText, 1));
                }
            }
        });

        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtSearch.setText("");
                sorter.setRowFilter(null);
            }
        });

        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                String searchText = txtSearch.getText().trim();
                if (searchText.isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + searchText, 1));
                }
            }
        });

        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String result = controller.addCustomer(
                    txtName.getText().trim(),
                    txtAadhar.getText().trim(),
                    txtMobile.getText().trim(),
                    txtEmail.getText().trim(),
                    txtAddress.getText().trim()
                );
                if (result.equals("SUCCESS")) {
                    loadCustomerData();
                    JOptionPane.showMessageDialog(null, "Customer Added Successfully");
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(null, result);
                }
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String result = controller.updateCustomer(
                    selectedCustomerId,
                    txtName.getText().trim(),
                    txtAadhar.getText().trim(),
                    txtMobile.getText().trim(),
                    txtEmail.getText().trim(),
                    txtAddress.getText().trim()
                );
                if (result.equals("SUCCESS")) {
                    JOptionPane.showMessageDialog(null, "Customer Updated");
                    loadCustomerData();
                } else {
                    JOptionPane.showMessageDialog(null, result);
                }
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selectedCustomerId == 0) {
                    JOptionPane.showMessageDialog(null, "Select Customer First");
                    return;
                }
                int choice = JOptionPane.showConfirmDialog(null,
                    "Delete Selected Customer?", "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);
                if (choice == JOptionPane.YES_OPTION) {
                    String result = controller.deleteCustomer(selectedCustomerId);
                    if (result.equals("SUCCESS")) {
                        JOptionPane.showMessageDialog(null, "Customer Deleted");
                        loadCustomerData();
                        clearFields();
                        selectedCustomerId = 0;
                    } else {
                        JOptionPane.showMessageDialog(null, result);
                    }
                }
            }
        });
    }

    // Button banana - color ke saath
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

    private void clearFields() {
        txtName.setText("");
        txtAadhar.setText("");
        txtMobile.setText("");
        txtEmail.setText("");
        txtAddress.setText("");
    }

    private void loadCustomerData() {
        Vector<Vector<Object>> data = controller.getAllCustomers();
        tableModel.setRowCount(0);
        for (Vector<Object> row : data) {
            tableModel.addRow(row);
        }
    }

    public void refreshData() {
        loadCustomerData();
    }
}