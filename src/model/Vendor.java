package model;

public class Vendor {

    private int vendorId;
    private String vendorName;
    private String mobile;

    // Default Constructor
    public Vendor() {
    }

    // Parameterized Constructor
    public Vendor(String vendorName, String mobile) {
        this.vendorName = vendorName;
        this.mobile = mobile;
    }

    // Getter and Setter

    public int getVendorId() {
        return vendorId;
    }

    public void setVendorId(int vendorId) {
        this.vendorId = vendorId;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
}