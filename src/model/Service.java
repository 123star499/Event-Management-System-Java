package model;

public class Service {

    private int serviceId;
    private String serviceName;
    private double serviceAmount;
    private int vendorId;

    public Service() {
    }

    public Service(String serviceName, double serviceAmount, int vendorId) {
        this.serviceName = serviceName;
        this.serviceAmount = serviceAmount;
        this.vendorId = vendorId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public double getServiceAmount() {
        return serviceAmount;
    }

    public void setServiceAmount(double serviceAmount) {
        this.serviceAmount = serviceAmount;
    }

    public int getVendorId() {
        return vendorId;
    }

    public void setVendorId(int vendorId) {
        this.vendorId = vendorId;
    }
}