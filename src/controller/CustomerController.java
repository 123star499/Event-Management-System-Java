package controller;

import dao.CustomerDAO;
import model.Customer;
import java.util.Vector;

public class CustomerController {
    private CustomerDAO dao;
    public CustomerController() {
        dao = new CustomerDAO();
    }
    private String validateCustomer(int customerId, String name, String aadhar, String mobile, String email, String address, boolean isUpdate) {
        name = name.trim();
        email = email.trim();
        address = address.trim();
        if(name.isEmpty())
            return "Customer Name Required";
        if(name.length() < 2)
            return "Name Must Be At Least 2 Characters";
        if(!name.matches("[a-zA-Z ]+"))
            return "Name Can Contain Only Letters";
        if(aadhar.isEmpty())
            return "Aadhaar Required";
        if(!aadhar.matches("[1-9]\\d{11}"))
            return "Enter Valid 12 Digit Aadhaar";
        if(mobile.isEmpty())
            return "Mobile Number Required";
        if(!mobile.matches("\\d{10}"))
            return "Mobile Must Be Exactly 10 Digits";
        if(!mobile.matches("[6-9]\\d{9}"))
            return "Enter Valid Indian Mobile Number";
        if(email.isEmpty())
            return "Email Required";
        if(!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
            return "Enter Valid Email";
        if(address.isEmpty())
            return "Address Required";
        if(address.length() < 4)
            return "Address Must Be At Least 4 Characters";
        if(!isUpdate) {
            if(dao.isAadharExists(aadhar))
                return "Aadhaar Already Exists";
            if(dao.isMobileExists(mobile))
                return "Mobile Number Already Exists";
            if(dao.isEmailExists(email))
                return "Email Already Exists";
        } else {
            if(dao.isAadharExistsForUpdate(aadhar, customerId))
                return "Aadhaar Already Exists";
            if(dao.isMobileExistsForUpdate(mobile, customerId))
                return "Mobile Number Already Exists";
            if(dao.isEmailExistsForUpdate(email, customerId))
                return "Email Already Exists";
        }
        return "SUCCESS";
    }
    public String addCustomer(String name, String aadhar, String mobile, String email, String address) {
        String validation = validateCustomer(0, name, aadhar, mobile, email, address, false);
        if(!validation.equals("SUCCESS"))
            return validation;
        Customer customer = new Customer(name, aadhar, mobile, email, address);
        boolean status = dao.addCustomer(customer);
        return status ? "SUCCESS" : "Customer Not Added";
    }
    public String updateCustomer(int id, String name, String aadhar, String mobile, String email, String address) {
        if(id == 0)
            return "Select Customer First";
        String validation = validateCustomer(id, name, aadhar, mobile, email, address, true);
        if(!validation.equals("SUCCESS"))
            return validation;
        Customer customer = new Customer();
        customer.setCustomerId(id);
        customer.setCustomerName(name);
        customer.setAadhar(aadhar);
        customer.setMobile(mobile);
        customer.setEmail(email);
        customer.setAddress(address);
        boolean status = dao.updateCustomer(customer);
        return status ? "SUCCESS" : "Update Failed";
    }
    public String deleteCustomer(int id) {
        if(id == 0)
            return "Select Customer First";
        boolean status = dao.deleteCustomer(id);
        return status ? "SUCCESS" : "Delete Failed";
    }
    public Vector<Vector<Object>> getAllCustomers() {
        return dao.getAllCustomers();
    }
}