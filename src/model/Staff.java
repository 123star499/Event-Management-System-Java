package model;

public class Staff {

    private int staffId;
    private String staffName;
    private String role;
    private String mobile;

    public Staff() {
    }

    public Staff(String staffName, String role, String mobile) {
        this.staffName = staffName;
        this.role = role;
        this.mobile = mobile;
    }

    public int getStaffId() {
        return staffId;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
}