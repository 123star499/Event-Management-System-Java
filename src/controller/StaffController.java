package controller;

import dao.StaffDAO;
import model.Staff;
import java.util.Vector;

public class StaffController {

    private StaffDAO dao;

    public StaffController() {
        this.dao = new StaffDAO();
    }

    public String addStaff(String name, String role, String mobile) {
        if (name.isEmpty()) return "Staff Name is required";
        if (name.length() < 2) return "Staff Name must contain at least 2 characters";
        if (!name.matches("[a-zA-Z ]+")) return "Staff Name can contain only letters";
        if (role.isEmpty()) return "Role is required";
        if (role.length() < 2) return "Role must contain at least 2 characters";
        if (!role.matches("[a-zA-Z ]+")) return "Role can contain only letters";
        if (mobile.length() != 10 || !mobile.matches("\\d+")) return "Mobile must be exactly 10 digits";

        Staff staff = new Staff();
        staff.setStaffName(name);
        staff.setRole(role);
        staff.setMobile(mobile);

        boolean status = dao.addStaff(staff);
        return status ? "SUCCESS" : "Staff Not Added";
    }

    public String updateStaff(int selectedStaffId, String name, String role, String mobile) {
        if (selectedStaffId == 0) return "Select Staff First";
        if (name.isEmpty()) return "Staff Name is required";
        if (name.length() < 2) return "Staff Name must contain at least 2 characters";
        if (!name.matches("[a-zA-Z ]+")) return "Staff Name can contain only letters";
        if (role.isEmpty()) return "Role is required";
        if (role.length() < 2) return "Role must contain at least 2 characters";
        if (!role.matches("[a-zA-Z ]+")) return "Role can contain only letters";
        if (mobile.length() != 10 || !mobile.matches("\\d+")) return "Mobile must be exactly 10 digits";

        Staff staff = new Staff();
        staff.setStaffId(selectedStaffId);
        staff.setStaffName(name);
        staff.setRole(role);
        staff.setMobile(mobile);

        boolean status = dao.updateStaff(staff);
        return status ? "SUCCESS" : "Update Failed";
    }

    public String deleteStaff(int selectedStaffId) {
        if (selectedStaffId == 0) return "Select Staff First";
        boolean status = dao.deleteStaff(selectedStaffId);
        return status ? "SUCCESS" : "Delete Failed";
    }

    public Vector<Vector<Object>> getAllStaff() {
        return dao.getAllStaff();
    }
}