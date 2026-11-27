package view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import controller.EventTeamController;

public class EventTeamPanel extends JPanel {

    private static final Color DARK_BLUE  = new Color(13, 31, 69);
    private static final Color GOLD       = new Color(212, 175, 55);
    private static final Color WHITE      = Color.WHITE;
    private static final Color LIGHT_GREY = new Color(245, 245, 250);
    private static final Color GREEN      = new Color(34, 139, 34);
    private static final Color RED        = new Color(180, 30, 30);
    private static final Color BLUE_BTN   = new Color(30, 90, 180);

    private JComboBox<String> cmbBooking, cmbStaff;
    private JTable table;
    private DefaultTableModel tableModel;
    private int selectedTeamId = 0;

    private EventTeamController controller = new EventTeamController();

    public EventTeamPanel() {
        setLayout(null);
        setBackground(LIGHT_GREY);

        // =============================================
        // TITLE
        // =============================================
        JLabel lblTitle = new JLabel("Event Team Management");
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
        formCard.setBounds(30, 55, 620, 130);
        formCard.setBackground(WHITE);
        formCard.setBorder(BorderFactory.createLineBorder(GOLD, 2));
        add(formCard);

        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font fieldFont = new Font("Arial", Font.PLAIN, 14);

        // Booking
        JLabel lblBooking = new JLabel("Booking");
        lblBooking.setBounds(20, 20, 160, 30);
        lblBooking.setFont(labelFont);
        lblBooking.setForeground(DARK_BLUE);

        // CHANGE 1: pehle placeholder add karo, phir actual list
        cmbBooking = new JComboBox<>();
        cmbBooking.addItem("-- Select Booking --");          // placeholder
        for (String item : controller.getBookingList()) {
            cmbBooking.addItem(item);
        }
        cmbBooking.setBounds(190, 20, 400, 32);
        cmbBooking.setFont(fieldFont);
        cmbBooking.setBackground(WHITE);
        cmbBooking.setBorder(BorderFactory.createLineBorder(GOLD, 1));
        formCard.add(lblBooking); formCard.add(cmbBooking);

        // Staff
        JLabel lblStaff = new JLabel("Staff");
        lblStaff.setBounds(20, 75, 160, 30);
        lblStaff.setFont(labelFont);
        lblStaff.setForeground(DARK_BLUE);

        // CHANGE 2: pehle placeholder add karo, phir actual list
        cmbStaff = new JComboBox<>();
        cmbStaff.addItem("-- Select Staff --");              // placeholder
        for (String item : controller.getStaffList()) {
            cmbStaff.addItem(item);
        }
        cmbStaff.setBounds(190, 75, 400, 32);
        cmbStaff.setFont(fieldFont);
        cmbStaff.setBackground(WHITE);
        cmbStaff.setBorder(BorderFactory.createLineBorder(GOLD, 1));
        formCard.add(lblStaff); formCard.add(cmbStaff);

        // =============================================
        // BUTTONS
        // =============================================
        JButton btnSave   = makeButton("Save",   GREEN);
        JButton btnUpdate = makeButton("Update", BLUE_BTN);
        JButton btnDelete = makeButton("Delete", RED);

        btnSave.setBounds(30, 200, 130, 38);
        btnUpdate.setBounds(175, 200, 130, 38);
        btnDelete.setBounds(320, 200, 130, 38);

        add(btnSave); add(btnUpdate); add(btnDelete);

        // =============================================
        // TABLE
        // =============================================
        tableModel = new DefaultTableModel(
                new String[]{"ID", "Booking ID", "Staff Name"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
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

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(30, 255, 1000, 250);
        sp.setBorder(BorderFactory.createLineBorder(GOLD, 2));
        add(sp);

        loadTable();

        // =============================================
        // ACTION LISTENERS — same as before
        // =============================================
        table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    selectedTeamId = Integer.parseInt(
                        tableModel.getValueAt(row, 0).toString());
                }
            }
        });

        btnSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String result = controller.addEventTeam(
                    cmbBooking.getSelectedIndex(),
                    cmbStaff.getSelectedIndex(),
                    cmbBooking.getSelectedItem().toString(),
                    cmbStaff.getSelectedItem().toString()
                );
                if (result.equals("SUCCESS")) {
                    JOptionPane.showMessageDialog(null, "Saved Successfully");
                    loadTable();
                } else {
                    JOptionPane.showMessageDialog(null, result);
                }
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String result = controller.updateEventTeam(
                    selectedTeamId,
                    cmbBooking.getSelectedIndex(),
                    cmbStaff.getSelectedIndex(),
                    cmbBooking.getSelectedItem().toString(),
                    cmbStaff.getSelectedItem().toString()
                );
                if (result.equals("SUCCESS")) {
                    JOptionPane.showMessageDialog(null, "Updated");
                    loadTable();
                } else {
                    JOptionPane.showMessageDialog(null, result);
                }
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (selectedTeamId == 0) {
                    JOptionPane.showMessageDialog(null, "Select record first");
                    return;
                }
                if (JOptionPane.showConfirmDialog(null, "Delete?")
                        == JOptionPane.YES_OPTION) {
                    String result = controller.deleteEventTeam(selectedTeamId);
                    if (result.equals("SUCCESS")) {
                        JOptionPane.showMessageDialog(null, "Deleted");
                        loadTable();
                        selectedTeamId = 0;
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

    private void loadTable() {
        Vector<Vector<Object>> data = controller.getAllEventTeams();
        tableModel.setRowCount(0);
        for (Vector<Object> row : data) {
            tableModel.addRow(row);
        }
    }

    public void refreshData() {
        // CHANGE 3: refreshData mein bhi placeholder pehle add karo
        cmbBooking.removeAllItems();
        cmbBooking.addItem("-- Select Booking --");          // placeholder
        for (String item : controller.getBookingList()) {
            cmbBooking.addItem(item);
        }

        cmbStaff.removeAllItems();
        cmbStaff.addItem("-- Select Staff --");              // placeholder
        for (String item : controller.getStaffList()) {
            cmbStaff.addItem(item);
        }

        loadTable();
    }
}