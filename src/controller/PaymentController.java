package controller;

import dao.PaymentDAO;
import model.Payment;
import java.util.Vector;

public class PaymentController {

    private PaymentDAO dao;

    public PaymentController() {
        this.dao = new PaymentDAO();
    }

    // Booking dropdown ke liye list
    public Vector<String> getBookingList() {
        return dao.getBookingList();
    }

    // Table mein saare payments load karne ke liye
    public Vector<Payment> getAllPayments() {
        return dao.getAllPayments();
    }

    // Financial details - total, paid, remaining
    public double[] getFinancialDetails(int bookingId) {
        return dao.getFinancialDetails(bookingId);
    }

    public String addPayment(String selectedBooking, String amountText,
                              String paymentDateText, String paymentMode,
                              double remainingAmount) {
        // Validation
        String error = validateInput(selectedBooking, amountText);
        if (error != null) return error;

        double amountToPay = Double.parseDouble(amountText);
        if (amountToPay > remainingAmount) {
            return "Payment amount (" + amountToPay + ") cannot be greater than the Remaining Amount (" + remainingAmount + ").";
        }

        Payment p = buildPayment(0, selectedBooking, amountText, paymentDateText, paymentMode);
        boolean status = dao.addPayment(p);
        return status ? "SUCCESS" : "Failed to Save.";
    }

    public String updatePayment(int selectedPaymentId, String selectedBooking,
                                 String amountText, String paymentDateText,
                                 String paymentMode, double remainingAmount,
                                 double oldAmount) {
        if (selectedPaymentId == -1) return "Please select a record from the table first.";

        String error = validateInput(selectedBooking, amountText);
        if (error != null) return error;

        double amountToPay = Double.parseDouble(amountText);
        double maxAllowedAmount = remainingAmount + oldAmount;
        if (amountToPay > maxAllowedAmount) {
            return "Payment amount (" + amountToPay + ") cannot be greater than the Allowed Amount (" + maxAllowedAmount + ").";
        }

        Payment p = buildPayment(selectedPaymentId, selectedBooking, amountText, paymentDateText, paymentMode);
        boolean status = dao.updatePayment(p);
        return status ? "SUCCESS" : "Failed to Update.";
    }

    public String deletePayment(int selectedPaymentId) {
        if (selectedPaymentId == -1) return "Please select a record from the table first.";
        boolean status = dao.deletePayment(selectedPaymentId);
        return status ? "SUCCESS" : "Failed to Delete.";
    }

    // Validation - save aur update dono use karenge
    private String validateInput(String selectedBooking, String amountText) {
        if (selectedBooking == null || selectedBooking.equals("Select Booking ID")) {
            return "Please select a valid Booking.";
        }
        if (amountText.isEmpty()) return "Please enter an Amount.";
        try {
            double amount = Double.parseDouble(amountText);
            if (amount <= 0) return "Amount Must Be Greater Than Zero";
        } catch (NumberFormatException e) {
            return "Invalid Amount format.";
        }
        return null;
    }

    // Payment object banana - save aur update dono ke liye
    private Payment buildPayment(int paymentId, String selectedBooking,
                                  String amountText, String paymentDateText,
                                  String paymentMode) {
        int bookingId = Integer.parseInt(selectedBooking.split(" - ")[0]);
        double amount = Double.parseDouble(amountText);
        java.sql.Date paymentDate = java.sql.Date.valueOf(paymentDateText);
        return new Payment(paymentId, bookingId, paymentDate, amount, paymentMode);
    }
}