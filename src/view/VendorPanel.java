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

import controller.VendorController;

public class VendorPanel extends JPanel {

    private static final Color DARK_BLUE = new Color(13, 31, 69);
    private static final Color GOLD = new Color(212, 175, 55);
    private static final Color WHITE = Color.WHITE;
    private static final Color LIGHT_GREY = new Color(245, 245, 250);

    private static final Color GREEN = new Color(34, 139, 34);
    private static final Color RED = new Color(180, 30, 30);
    private static final Color BLUE_BTN = new Color(30, 90, 180);

    private JTextField txtVendorName;
    private JTextField txtMobile;

    private JTable table;
    private DefaultTableModel tableModel;

    private int selectedVendorId = 0;

    private VendorController controller =
            new VendorController();


    public VendorPanel() {

        System.out.println("VendorPanel Loaded");

        setLayout(null);

        setBackground(LIGHT_GREY);


        // =============================================
        // TITLE
        // =============================================

        JLabel lblTitle =
                new JLabel("Vendor Management");

        lblTitle.setBounds(0, 0, 1100, 45);

        lblTitle.setFont(
                new Font("Arial", Font.BOLD, 22));

        lblTitle.setForeground(WHITE);

        lblTitle.setOpaque(true);

        lblTitle.setBackground(DARK_BLUE);

        lblTitle.setHorizontalAlignment(
                JLabel.CENTER);

        add(lblTitle);


        // =============================================
        // FORM CARD
        // =============================================

        JPanel formCard =
                new JPanel();

        formCard.setLayout(null);

        formCard.setBounds(
                30, 55, 620, 130);

        formCard.setBackground(WHITE);

        formCard.setBorder(
                BorderFactory.createLineBorder(
                        GOLD, 2));

        add(formCard);


        Font labelFont =
                new Font("Arial", Font.BOLD, 14);

        Font fieldFont =
                new Font("Arial", Font.PLAIN, 14);


        // =============================================
        // VENDOR NAME
        // =============================================

        JLabel lblName =
                new JLabel("Vendor Name");

        lblName.setBounds(
                20, 20, 160, 30);

        lblName.setFont(labelFont);

        lblName.setForeground(DARK_BLUE);


        txtVendorName =
                new JTextField();

        txtVendorName.setBounds(
                190, 20, 400, 32);

        txtVendorName.setFont(fieldFont);

        txtVendorName.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                GOLD, 1),
                        BorderFactory.createEmptyBorder(
                                2, 8, 2, 8)));

        formCard.add(lblName);

        formCard.add(txtVendorName);


        // =============================================
        // MOBILE
        // =============================================

        JLabel lblMobile =
                new JLabel("Mobile");

        lblMobile.setBounds(
                20, 75, 160, 30);

        lblMobile.setFont(labelFont);

        lblMobile.setForeground(DARK_BLUE);


        txtMobile =
                new JTextField();

        txtMobile.setBounds(
                190, 75, 400, 32);

        txtMobile.setFont(fieldFont);

        txtMobile.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                GOLD, 1),
                        BorderFactory.createEmptyBorder(
                                2, 8, 2, 8)));

        formCard.add(lblMobile);

        formCard.add(txtMobile);


        // =============================================
        // BUTTONS
        // =============================================

        JButton btnSave =
                makeButton("Save", GREEN);

        JButton btnUpdate =
                makeButton("Update", BLUE_BTN);

        JButton btnDelete =
                makeButton("Delete", RED);


        btnSave.setBounds(
                30, 200, 130, 38);

        btnUpdate.setBounds(
                175, 200, 130, 38);

        btnDelete.setBounds(
                320, 200, 130, 38);


        add(btnSave);

        add(btnUpdate);

        add(btnDelete);


        // =============================================
        // TABLE
        // =============================================

        Vector<String> columns =
                new Vector<>();

        columns.add("ID");

        columns.add("Vendor Name");

        columns.add("Mobile");


        tableModel =
                new DefaultTableModel(
                        columns, 0) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column) {

                return false;
            }
        };


        table =
                new JTable(tableModel);


        table.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13));


        table.setRowHeight(28);


        table.setGridColor(
                new Color(220, 220, 220));


        table.setSelectionBackground(
                GOLD);


        table.setSelectionForeground(
                DARK_BLUE);


        table.setBackground(WHITE);


        // =============================================
        // TABLE HEADER
        // =============================================

        JTableHeader header =
                table.getTableHeader();


        header.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13));


        header.setBackground(
                DARK_BLUE);


        header.setForeground(
                GOLD);


        header.setPreferredSize(
                new java.awt.Dimension(
                        0, 35));


        // =============================================
        // ALTERNATING ROW COLORS
        // =============================================

        table.setDefaultRenderer(
                Object.class,
                new DefaultTableCellRenderer() {

            @Override
            public java.awt.Component
            getTableCellRendererComponent(
                    JTable t,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int col) {

                super.getTableCellRendererComponent(
                        t,
                        value,
                        isSelected,
                        hasFocus,
                        row,
                        col);


                if (!isSelected) {

                    setBackground(
                            row % 2 == 0
                            ? WHITE
                            : new Color(
                                240, 245, 255));

                    setForeground(
                            DARK_BLUE);
                }


                setBorder(
                        BorderFactory.createEmptyBorder(
                                0, 8, 0, 8));


                return this;
            }
        });


        // =============================================
        // SCROLL PANE
        // =============================================

        JScrollPane scrollPane =
                new JScrollPane(table);


        scrollPane.setBounds(
                30, 255, 1000, 335);


        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        GOLD, 2));


        add(scrollPane);


        // =============================================
        // LOAD DATA
        // =============================================

        loadVendorData();


        // =============================================
        // TABLE SELECTION
        // =============================================

        table.getSelectionModel()
                .addListSelectionListener(
                        new ListSelectionListener() {

            @Override
            public void valueChanged(
                    ListSelectionEvent e) {

                int row =
                        table.getSelectedRow();


                if (row >= 0) {

                    selectedVendorId =
                            Integer.parseInt(
                                tableModel
                                .getValueAt(
                                    row, 0)
                                .toString());


                    txtVendorName.setText(
                            tableModel
                            .getValueAt(
                                row, 1)
                            .toString());


                    txtMobile.setText(
                            tableModel
                            .getValueAt(
                                row, 2)
                            .toString());
                }
            }
        });


        // =============================================
        // SAVE BUTTON
        // =============================================

        btnSave.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                String result =
                        controller.addVendor(
                                txtVendorName
                                .getText()
                                .trim(),

                                txtMobile
                                .getText()
                                .trim()
                        );


                if (result.equals(
                        "SUCCESS")) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Vendor Added Successfully");


                    loadVendorData();

                    clearFields();

                    selectedVendorId = 0;

                }
                else {

                    JOptionPane.showMessageDialog(
                            null,
                            result);
                }
            }
        });


        // =============================================
        // UPDATE BUTTON
        // =============================================

        btnUpdate.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                String result =
                        controller.updateVendor(

                                selectedVendorId,

                                txtVendorName
                                .getText()
                                .trim(),

                                txtMobile
                                .getText()
                                .trim()
                        );


                if (result.equals(
                        "SUCCESS")) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Vendor Updated Successfully");


                    loadVendorData();

                    clearFields();

                    selectedVendorId = 0;

                }
                else {

                    JOptionPane.showMessageDialog(
                            null,
                            result);
                }
            }
        });


        // =============================================
        // DELETE BUTTON
        // =============================================

        btnDelete.addActionListener(
                new ActionListener() {

            @Override
            public void actionPerformed(
                    ActionEvent e) {

                if (selectedVendorId == 0) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Select Vendor First");

                    return;
                }


                int choice =
                        JOptionPane.showConfirmDialog(
                                null,

                                "Delete Selected Vendor?",

                                "Confirm Delete",

                                JOptionPane.YES_NO_OPTION);


                if (choice ==
                        JOptionPane.YES_OPTION) {

                    String result =
                            controller.deleteVendor(
                                    selectedVendorId);


                    if (result.equals(
                            "SUCCESS")) {

                        JOptionPane.showMessageDialog(
                                null,
                                "Vendor Deleted Successfully");


                        loadVendorData();

                        clearFields();

                        selectedVendorId = 0;

                    }
                    else {

                        JOptionPane.showMessageDialog(
                                null,
                                result);
                    }
                }
            }
        });
    }


    // =============================================
    // BUTTON DESIGN
    // =============================================

    private JButton makeButton(
            String text,
            Color bg) {

        JButton btn =
                new JButton(text);


        btn.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14));


        btn.setBackground(bg);

        btn.setForeground(WHITE);

        btn.setFocusPainted(false);

        btn.setBorderPainted(false);

        btn.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR));

        btn.setOpaque(true);


        return btn;
    }


    // =============================================
    // CLEAR FIELDS
    // =============================================

    private void clearFields() {

        txtVendorName.setText("");

        txtMobile.setText("");

        table.clearSelection();
    }


    // =============================================
    // LOAD VENDOR DATA
    // =============================================

    private void loadVendorData() {

        Vector<Vector<Object>> data =
                controller.getAllVendors();


        tableModel.setRowCount(0);


        for (Vector<Object> row : data) {

            tableModel.addRow(row);
        }
    }


    // =============================================
    // REFRESH DATA
    // =============================================

    public void refreshData() {

        loadVendorData();
    }
}