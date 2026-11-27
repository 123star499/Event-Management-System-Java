package view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import controller.ServiceController;
import dao.VendorDAO;

public class ServicePanel extends JPanel {

    private static final Color DARK_BLUE  = new Color(13, 31, 69);
    private static final Color GOLD       = new Color(212, 175, 55);
    private static final Color WHITE      = Color.WHITE;
    private static final Color LIGHT_GREY = new Color(245, 245, 250);
    private static final Color GREEN      = new Color(34, 139, 34);
    private static final Color RED        = new Color(180, 30, 30);
    private static final Color BLUE_BTN   = new Color(30, 90, 180);

    private JComboBox<String> cmbServiceName;
    private JTextField txtServiceAmount;
    private JComboBox<String> cmbVendor;
    private JTable table;
    private DefaultTableModel tableModel;
    private int selectedServiceId = 0;

    private ServiceController controller = new ServiceController();

    public ServicePanel() {
        System.out.println("ServicePanel Loaded");
        setLayout(null);
        setBackground(LIGHT_GREY);

        // =============================================
        // TITLE
        // =============================================
        JLabel lblTitle = new JLabel("Service Management");
        lblTitle.setBounds(0, 0, 1100, 45);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(WHITE);
        lblTitle.setOpaque(true);
        lblTitle.setBackground(DARK_BLUE);
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        add(lblTitle);

        // =============================================
        // FORM CARD
        // =============================================
        JPanel formCard = new JPanel();
        formCard.setLayout(null);
        formCard.setBounds(30, 55, 620, 185);
        formCard.setBackground(WHITE);
        formCard.setBorder(BorderFactory.createLineBorder(GOLD, 2));
        add(formCard);

        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font fieldFont = new Font("Arial", Font.PLAIN, 14);

        // Service Name
        JLabel lblName = new JLabel("Service Name");
        lblName.setBounds(20, 20, 160, 30);
        lblName.setFont(labelFont);
        lblName.setForeground(DARK_BLUE);

        cmbServiceName = new JComboBox<>();
        cmbServiceName.setBounds(190, 20, 400, 32);
        cmbServiceName.setFont(fieldFont);
        cmbServiceName.setBackground(WHITE);
        cmbServiceName.setBorder(BorderFactory.createLineBorder(GOLD, 1));

        formCard.add(lblName);
        formCard.add(cmbServiceName);

        // Service Amount
        JLabel lblAmount = new JLabel("Service Amount");
        lblAmount.setBounds(20, 75, 160, 30);
        lblAmount.setFont(labelFont);
        lblAmount.setForeground(DARK_BLUE);
        txtServiceAmount = new JTextField();
        txtServiceAmount.setBounds(190, 75, 400, 32);
        txtServiceAmount.setFont(fieldFont);
        txtServiceAmount.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)));
        formCard.add(lblAmount); formCard.add(txtServiceAmount);

        // Vendor
        JLabel lblVendor = new JLabel("Vendor");
        lblVendor.setBounds(20, 130, 160, 30);
        lblVendor.setFont(labelFont);
        lblVendor.setForeground(DARK_BLUE);
        cmbVendor = new JComboBox<>();
        cmbVendor.setBounds(190, 130, 400, 32);
        cmbVendor.setFont(fieldFont);
        cmbVendor.setBackground(WHITE);
        cmbVendor.setBorder(BorderFactory.createLineBorder(GOLD, 1));
        formCard.add(lblVendor); formCard.add(cmbVendor);

        // Vendor list - Controller se lenge
        cmbVendor.addItem("Select Vendor");
        
        Vector<String> vendors = controller.getVendorList();
        for (String vendor : vendors) {
            cmbVendor.addItem(vendor);
        }

        loadServiceNames();

        // =============================================
        // BUTTONS
        // =============================================
        JButton btnSave   = makeButton("Save",   GREEN);
        JButton btnUpdate = makeButton("Update", BLUE_BTN);
        JButton btnDelete = makeButton("Delete", RED);

        btnSave.setBounds(30, 255, 130, 38);
        btnUpdate.setBounds(175, 255, 130, 38);
        btnDelete.setBounds(320, 255, 130, 38);

        add(btnSave); add(btnUpdate); add(btnDelete);

        // =============================================
        // TABLE
        // =============================================
        Vector<String> columns = new Vector<>();
        columns.add("ID");
        columns.add("Service Name");
        columns.add("Amount");
        columns.add("Vendor");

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

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 310, 1000, 280);
        scrollPane.setBorder(BorderFactory.createLineBorder(GOLD, 2));
        add(scrollPane);

        loadServiceData();

        // =============================================
        // ACTION LISTENERS — same as before
        // =============================================
        table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    selectedServiceId = Integer.parseInt(
                        tableModel.getValueAt(row, 0).toString());
                    
                    cmbServiceName.setSelectedItem(tableModel.getValueAt(row, 1).toString());
                    txtServiceAmount.setText(tableModel.getValueAt(row, 2).toString());
                    
                    // Yahan table ke 4th column (Index 3) me vendor ka data aa raha hai jese "1 - Rajasthan Catering"
                    String vendorNameWithId = tableModel.getValueAt(row, 3).toString();
                    
                    // Dropdown me se match karke vendor select karne ke liye loop chalayein
                    for (int i = 0; i < cmbVendor.getItemCount(); i++) {
                        String item = cmbVendor.getItemAt(i);
                        if (item.startsWith(vendorNameWithId.split(" - ")[0] + " -") || item.equals(vendorNameWithId)) {
                            cmbVendor.setSelectedIndex(i);
                            break;
                        }
                    }
                }
            }
        });

        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (cmbServiceName.getSelectedIndex() == 0) {
                    JOptionPane.showMessageDialog(null, "Please Select Service Name");
                    return;
                }

                if (cmbVendor.getSelectedIndex() == 0) {
                    JOptionPane.showMessageDialog(null, "Please Select Vendor");
                    return;
                }

                String result = controller.addService(
                    cmbServiceName.getSelectedItem().toString(),
                    txtServiceAmount.getText().trim(),
                    getSelectedVendorId()
                );

                if (result.equals("SUCCESS")) {
                    JOptionPane.showMessageDialog(null, "Service Added Successfully");
                    loadServiceData();
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(null, result);
                }
            }
        });

        btnUpdate.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                if (cmbServiceName.getSelectedIndex() == 0) {
                    JOptionPane.showMessageDialog(null, "Please Select Service Name");
                    return;
                }

                if (cmbVendor.getSelectedIndex() == 0) {
                    JOptionPane.showMessageDialog(null, "Please Select Vendor");
                    return;
                }

                String result = controller.updateService(
                    selectedServiceId,
                    cmbServiceName.getSelectedItem().toString(),
                    txtServiceAmount.getText().trim(),
                    getSelectedVendorId()
                );

                if (result.equals("SUCCESS")) {

                    JOptionPane.showMessageDialog(null, "Service Updated");
                    loadServiceData();
                    clearFields();             
                    selectedServiceId = 0;

                } else {

                    JOptionPane.showMessageDialog(null, result);

                }
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selectedServiceId == 0) {
                    JOptionPane.showMessageDialog(null, "Select Service First");
                    return;
                }
                int choice = JOptionPane.showConfirmDialog(null,
                    "Delete Selected Service?", "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);
                if (choice == JOptionPane.YES_OPTION) {
                    String result = controller.deleteService(selectedServiceId);
                    if (result.equals("SUCCESS")) {
                        JOptionPane.showMessageDialog(null, "Service Deleted");
                        loadServiceData();
                        clearFields();
                        selectedServiceId = 0;
                    } else {
                        JOptionPane.showMessageDialog(null, result);
                    }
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

    private int getSelectedVendorId() {
        String vendor = cmbVendor.getSelectedItem().toString();
        return Integer.parseInt(vendor.split(" - ")[0]);
    }

    private void clearFields() {

        if (cmbServiceName.getItemCount() > 0) {
            cmbServiceName.setSelectedIndex(0);
        }

        txtServiceAmount.setText("");

        if (cmbVendor.getItemCount() > 0) {
            cmbVendor.setSelectedIndex(0);
        }
    }

    private void loadServiceData() {
        Vector<Vector<Object>> data = controller.getAllServices();
        tableModel.setRowCount(0);
        for (Vector<Object> row : data) {
            tableModel.addRow(row);
        }
    }

    public void refreshData() {
        cmbVendor.removeAllItems();
        cmbVendor.addItem("Select Vendor");
        VendorDAO vendorDAO = new VendorDAO();
        Vector<String> vendors = vendorDAO.getVendorList();
        for (String vendor : vendors) {
            cmbVendor.addItem(vendor);
        }
        loadServiceNames();
        loadServiceData();
    }

    private void loadServiceNames() {

        cmbServiceName.removeAllItems();
        cmbServiceName.addItem("Select Service Name");

        Vector<String> services = controller.getServiceList();

        for (String service : services) {
            cmbServiceName.addItem(service);
        }

        cmbServiceName.setSelectedIndex(0);
    }

    
}