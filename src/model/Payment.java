package model;

import java.sql.Date;

public class Payment {

    private int paymentId;
    private int bookingId;
    private Date paymentDate;
    private double amount;
    private String paymentMode;
    private String customerName;

    public Payment(
            int bookingId,
            Date paymentDate,
            double amount,
            String paymentMode) {

        this.bookingId = bookingId;
        this.paymentDate = paymentDate;
        this.amount = amount;
        this.paymentMode = paymentMode;
    }

    public Payment(
            int paymentId,
            int bookingId,
            String customerName,
            Date paymentDate,
            double amount,
            String paymentMode) {

        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.paymentDate = paymentDate;
        this.amount = amount;
        this.paymentMode = paymentMode;
    }

    public Payment(
            int paymentId,
            int bookingId,
            Date paymentDate,
            double amount,
            String paymentMode) {

        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.paymentDate = paymentDate;
        this.amount = amount;
        this.paymentMode = paymentMode;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }
}