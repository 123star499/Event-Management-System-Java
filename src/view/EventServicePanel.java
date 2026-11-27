package view;

import controller.EventServiceController;
import java.awt.Color;

import java.awt.Font;
import java.util.ArrayList;
import java.util.Vector;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class EventServicePanel extends JPanel {

    private JComboBox<String> cmbEvent;
    private ArrayList<JCheckBox> serviceCheckBoxes = new ArrayList<>();
    private JPanel serviceCheckboxPanel;
    private JScrollPane serviceScroll;

    private JTextField txtSearch;

    private JButton btnSave;
    private JButton btnDelete;
    private JButton btnFind;
    private JButton btnClear;

    private JTable table;
    private DefaultTableModel model;

    private EventServiceController controller;

    public EventServicePanel() {

    controller = new EventServiceController();

    setLayout(null);
    setBackground(Color.WHITE);

    Font heading = new Font("Arial", Font.BOLD, 22);
    Font normal = new Font("Arial", Font.PLAIN, 15);
    Font button = new Font("Arial", Font.BOLD, 14);

    Color navyBlue = new Color(10,25,74);
    Color gold = new Color(212,175,55);

    JLabel lblTitle = new JLabel("EVENT SERVICE MANAGEMENT");
    lblTitle.setFont(heading);
    lblTitle.setForeground(navyBlue);
    lblTitle.setBounds(360,20,420,35);
    add(lblTitle);

    JPanel formPanel = new JPanel();
    formPanel.setLayout(null);
    formPanel.setBorder(BorderFactory.createLineBorder(gold,2));
    formPanel.setBackground(Color.WHITE);
    formPanel.setBounds(40,70,980,230);
    add(formPanel);

    JLabel lblEvent = new JLabel("Event");
    lblEvent.setFont(normal);
    lblEvent.setBounds(40,30,120,30);
    formPanel.add(lblEvent);

    cmbEvent = new JComboBox<String>();

    Vector<String> eventList =
            controller.getEventList();

    for(String s : eventList){

        cmbEvent.addItem(s);
    }

    cmbEvent.setBounds(170,30,320,32);
    formPanel.add(cmbEvent);

    JLabel lblService = new JLabel("Service");
    lblService.setFont(normal);
    lblService.setBounds(40,85,120,30);
    formPanel.add(lblService);

    // Checkboxes ke liye panel
    serviceCheckboxPanel = new JPanel();
    serviceCheckboxPanel.setLayout(new BoxLayout(serviceCheckboxPanel, BoxLayout.Y_AXIS));
    serviceCheckboxPanel.setBackground(Color.WHITE);

    // ScrollPane taaki saari 30-40 services scroll ho sakein
    serviceScroll = new JScrollPane(serviceCheckboxPanel);
    serviceScroll.setBounds(170,75,320,95); // height 95 di hai taaki 3-4 services dikhein aur baki scroll ho jayein
    serviceScroll.setBorder(BorderFactory.createLineBorder(Color.GRAY));
    formPanel.add(serviceScroll);

    // Form panel ki height thodi badha dete hain taaki niche buttons adjust ho sakein
    formPanel.setBounds(40,70,980,215);

    btnSave = new JButton("Save");
    btnSave.setBounds(620,25,130,35);
    btnSave.setFont(button);
    btnSave.setBackground(new Color(0,153,0));
    btnSave.setForeground(Color.WHITE);
    formPanel.add(btnSave);

    btnDelete = new JButton("Delete");
    btnDelete.setBounds(780,25,130,35);
    btnDelete.setFont(button);
    btnDelete.setBackground(Color.RED);
    btnDelete.setForeground(Color.WHITE);
    formPanel.add(btnDelete);

    JLabel lblSearch = new JLabel("Search");
    lblSearch.setFont(normal);
    lblSearch.setBounds(40,182,120,25);
    formPanel.add(lblSearch);

    txtSearch = new JTextField();
    txtSearch.setBounds(170,180,250,30);
    formPanel.add(txtSearch);

    btnFind = new JButton("Find");
    btnFind.setBounds(435,180,85,30);
    btnFind.setFont(button);
    formPanel.add(btnFind);

    btnClear = new JButton("Clear");
    btnClear.setBounds(525,180,85,30);
    btnClear.setFont(button);
    formPanel.add(btnClear);

    model = new DefaultTableModel();

    model.addColumn("Event ID");
    model.addColumn("Event Name");
    model.addColumn("Service ID");
    model.addColumn("Service Name");

    table = new JTable(model){

        public boolean isCellEditable(int row,int column){

            return false;
        }
    };

    table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 15));
    table.getTableHeader().setBackground(gold);
    table.getTableHeader().setForeground(navyBlue);

    table.setFont(new Font("Arial", Font.PLAIN, 14));

    table.setRowSelectionAllowed(true);
    table.setShowGrid(true);
    table.setFillsViewportHeight(true);

    table.addMouseListener(new java.awt.event.MouseAdapter() {

        public void mouseClicked(java.awt.event.MouseEvent evt) {

            tableMouseClicked(evt);
        }
    });

    JScrollPane sp = new JScrollPane(table);

    sp.setBorder(BorderFactory.createLineBorder(gold,2));

    sp.setBounds(40, 315, 980, 305);

    add(sp);

    btnSave.setBackground(new Color(34,139,34));
    btnSave.setForeground(Color.WHITE);
    btnSave.setFocusPainted(false);
    btnSave.setFont(new Font("Arial",Font.BOLD,14));

    btnDelete.setBackground(new Color(178,34,34));
    btnDelete.setForeground(Color.WHITE);
    btnDelete.setFocusPainted(false);
    btnDelete.setFont(new Font("Arial",Font.BOLD,14));

    btnFind.setBackground(new Color(30,144,255));
    btnFind.setForeground(Color.WHITE);
    btnFind.setFocusPainted(false);
    btnFind.setFont(new Font("Arial",Font.BOLD,14));

    btnClear.setBackground(new Color(255,140,0));
    btnClear.setForeground(Color.WHITE);
    btnClear.setFocusPainted(false);
    btnClear.setFont(new Font("Arial",Font.BOLD,14));

    txtSearch.setFont(new Font("Arial",Font.PLAIN,14));
    txtSearch.setBorder(BorderFactory.createLineBorder(Color.GRAY));

    cmbEvent.setFont(new Font("Arial",Font.PLAIN,14));

    table.getTableHeader().setReorderingAllowed(false);
    table.setRowHeight(25);
    table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    loadServiceCheckboxes();
    refreshData();

    btnSave.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btnSaveActionPerformed(evt);
        }
    });

    btnDelete.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btnDeleteActionPerformed(evt);
        }
    });

    btnFind.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btnFindActionPerformed(evt);
        }
    });

    btnClear.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            btnClearActionPerformed(evt);
        }
    });

    
    }

    private void loadServiceCheckboxes() {
        serviceCheckboxPanel.removeAll();
        serviceCheckBoxes.clear();

        Vector<String> serviceList = controller.getServiceList();
        for (String s : serviceList) {
            if (!s.equals("Select Service")) {
                JCheckBox chk = new JCheckBox(s);
                chk.setFont(new Font("Arial", Font.PLAIN, 14));
                chk.setBackground(Color.WHITE);
                serviceCheckBoxes.add(chk);
                serviceCheckboxPanel.add(chk);
            }
        }
        serviceCheckboxPanel.revalidate();
        serviceCheckboxPanel.repaint();
    }
    
    public void refreshData() {

        model.setRowCount(0);

        Vector<Vector<Object>> data =
                controller.getAllMappings();

        for (Vector<Object> row : data) {

            model.addRow(row);
        }

        if (table.getColumnModel().getColumnCount() > 0) {

            table.getColumnModel().getColumn(0).setPreferredWidth(80);
            table.getColumnModel().getColumn(1).setPreferredWidth(280);
            table.getColumnModel().getColumn(2).setPreferredWidth(80);
            table.getColumnModel().getColumn(3).setPreferredWidth(280);
        }
    }

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {
        if (cmbEvent.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Please Select Event");
            cmbEvent.requestFocus();
            return;
        }

        // Check karein ki koi checkbox select kiya ya nahi
        ArrayList<String> selectedServices = new ArrayList<>();
        for (JCheckBox chk : serviceCheckBoxes) {
            if (chk.isSelected()) {
                selectedServices.add(chk.getText());
            }
        }

        if (selectedServices.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Select At Least One Service");
            return;
        }

        // Controller ko multiple services bhejne ke liye call karein
        String msg = controller.addMultipleMappings((String) cmbEvent.getSelectedItem(), selectedServices);

        if (msg.equals("SUCCESS")) {
            JOptionPane.showMessageDialog(this, "Services Saved Successfully to Event");
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, msg);
        }
    }   

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {

        if (table.getSelectedRow() == -1) {

            JOptionPane.showMessageDialog(this,
                    "Please Select Mapping From Table");

            return;
        }

        int option = JOptionPane.showConfirmDialog(

                this,

                "Do You Want To Delete This Mapping ?",

                "Confirm",

                JOptionPane.YES_NO_OPTION);

        if (option == JOptionPane.YES_OPTION) {

            int row = table.getSelectedRow();
            String eventStr = table.getValueAt(row, 0).toString() + " - " + table.getValueAt(row, 1).toString();
            String serviceStr = table.getValueAt(row, 2).toString() + " - " + table.getValueAt(row, 3).toString();

            String msg = controller.deleteMapping(eventStr, serviceStr);

            if (msg.equals("SUCCESS")) {

                JOptionPane.showMessageDialog(this,
                        "Mapping Deleted Successfully");

                clearForm();

            } else {

                JOptionPane.showMessageDialog(this, msg);
            }
        }
    }

    private void btnFindActionPerformed(java.awt.event.ActionEvent evt) {

        model.setRowCount(0);

        Vector<Vector<Object>> data =
                controller.searchMappings(txtSearch.getText().trim());

        for (Vector<Object> row : data) {

            model.addRow(row);
        }
    }

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {

        clearForm();
    }

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {
        int row = table.getSelectedRow();

        if(row != -1) {
            String event = table.getValueAt(row,0).toString() + " - " + table.getValueAt(row,1).toString();
            String serviceId = table.getValueAt(row,2).toString();
            String serviceName = table.getValueAt(row,3).toString();
            String targetServiceStr = serviceId + " - " + serviceName;

            cmbEvent.setSelectedItem(event);

            // Table se click karne par corresponding checkbox tick ho jaye
            for (JCheckBox chk : serviceCheckBoxes) {
                if (chk.getText().equals(targetServiceStr)) {
                    chk.setSelected(true);
                } else {
                    chk.setSelected(false); // Baaki uncheck kar sakte hain ya multiple rakh sakte hain
                }
            }
        }
    }

    private void clearForm() {
        cmbEvent.setSelectedIndex(0);
        
        // Saare checkboxes uncheck kar dein
        for (JCheckBox chk : serviceCheckBoxes) {
            chk.setSelected(false);
        }

        txtSearch.setText("");
        table.clearSelection();
        refreshData();
        cmbEvent.requestFocus();
    }
}