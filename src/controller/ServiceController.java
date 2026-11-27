package controller;

import dao.ServiceDAO;
import dao.VendorDAO;
import model.Service;
import java.util.Vector;

public class ServiceController {

    private ServiceDAO serviceDAO;
    private VendorDAO vendorDAO;

    public ServiceController() {
        this.serviceDAO = new ServiceDAO();
        this.vendorDAO = new VendorDAO();
    }

    // Vendor dropdown ke liye list
    public Vector<String> getVendorList() {
        return vendorDAO.getVendorList();
    }

    public String addService(String serviceName, String amountText, int vendorId) {
        if (serviceName.isEmpty()) return "Service Name is required";
        if (serviceName.length() < 2) return "Service Name must contain at least 2 characters";
        if (!serviceName.matches("[a-zA-Z ]+")) return "Service Name can contain only letters";

        double amount;
        try {
            amount = Double.parseDouble(amountText);
        } catch (Exception ex) {
            return "Amount must be numeric";
        }
        if (amount <= 0) return "Service Amount must be greater than 0";

        Service service = new Service();
        service.setServiceName(serviceName);
        service.setServiceAmount(amount);
        service.setVendorId(vendorId);

        boolean status = serviceDAO.addService(service);
        return status ? "SUCCESS" : "Service Not Added";
    }

    public String updateService(int selectedServiceId, String serviceName, 
                                 String amountText, int vendorId) {
        if (selectedServiceId == 0) return "Select Service First";
        if (serviceName.isEmpty()) return "Service Name is required";
        if (serviceName.length() < 2) return "Service Name must contain at least 2 characters";
        if (!serviceName.matches("[a-zA-Z ]+")) return "Service Name can contain only letters";

        double amount;
        try {
            amount = Double.parseDouble(amountText);
        } catch (Exception ex) {
            return "Amount must be numeric";
        }
        if (amount <= 0) return "Service Amount must be greater than 0";

        Service service = new Service();
        service.setServiceId(selectedServiceId);
        service.setServiceName(serviceName);
        service.setServiceAmount(amount);
        service.setVendorId(vendorId);

        boolean status = serviceDAO.updateService(service);
        return status ? "SUCCESS" : "Update Failed";
    }

    public String deleteService(int selectedServiceId) {
        if (selectedServiceId == 0) return "Select Service First";
        boolean status = serviceDAO.deleteService(selectedServiceId);
        return status ? "SUCCESS" : "Delete Failed";
    }

    public Vector<Vector<Object>> getAllServices() {
        return serviceDAO.getAllService();
    }

    public Vector<String> getServiceList() {
        return serviceDAO.getServiceList();
    }
}