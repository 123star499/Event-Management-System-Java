package controller;

import dao.VendorDAO;
import model.Vendor;
import java.util.Vector;

public class VendorController {

    private VendorDAO dao;

    public VendorController() {

        this.dao = new VendorDAO();
    }


    // ADD VENDOR
    public String addVendor(String name, String mobile) {

        String error = validate(name, mobile);

        if (error != null) {

            return error;
        }

        Vendor vendor =
                new Vendor(name, mobile);

        boolean status =
                dao.addVendor(vendor);

        return status
                ? "SUCCESS"
                : "Vendor Not Added";
    }


    // UPDATE VENDOR
    public String updateVendor(
            int selectedVendorId,
            String name,
            String mobile) {

        if (selectedVendorId == 0) {

            return "Select Vendor First";
        }

        String error =
                validate(name, mobile);

        if (error != null) {

            return error;
        }

        Vendor vendor =
                new Vendor();

        vendor.setVendorId(selectedVendorId);

        vendor.setVendorName(name);

        vendor.setMobile(mobile);

        boolean status =
                dao.updateVendor(vendor);

        return status
                ? "SUCCESS"
                : "Update Failed";
    }


    // DELETE VENDOR
    public String deleteVendor(int selectedVendorId) {

        if (selectedVendorId == 0) {

            return "Select Vendor First";
        }

        boolean status =
                dao.deleteVendor(selectedVendorId);

        return status
                ? "SUCCESS"
                : "Delete Failed";
    }


    // GET ALL VENDORS
    public Vector<Vector<Object>> getAllVendors() {

        return dao.getAllVendor();
    }


    // VALIDATION
    private String validate(
            String name,
            String mobile) {

        if (name == null ||
            name.trim().isEmpty()) {

            return "Vendor Name is required";
        }


        name = name.trim();


        if (name.length() < 2) {

            return "Vendor Name must contain at least 2 characters";
        }


        if (!name.matches("[a-zA-Z ]+")) {

            return "Vendor Name can contain only letters";
        }


        if (mobile == null ||
            mobile.trim().isEmpty()) {

            return "Mobile Number is required";
        }


        mobile = mobile.trim();


        if (mobile.length() != 10 ||
            !mobile.matches("\\d+")) {

            return "Mobile must be exactly 10 digits";
        }


        return null;
    }
}