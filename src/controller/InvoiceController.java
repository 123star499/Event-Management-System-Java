package controller;

import dao.InvoiceDAO;
import java.util.Vector;
import model.Invoice;

public class InvoiceController {

    private InvoiceDAO dao;

    public InvoiceController() {
        dao = new InvoiceDAO();
    }

    // Invoice Open
    public Invoice getInvoice(int bookingId) {
        return dao.getInvoiceDetails(bookingId);
    }

    // Search Table
    public Vector<Vector<Object>> searchBookings(String bookingId) {
        return dao.searchBookings(bookingId);
    }
}