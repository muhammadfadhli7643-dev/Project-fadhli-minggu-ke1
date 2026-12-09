package com.juaracoding.tugas;

public class OrderTestCase {

    // 1. Static Constant: toleransi perbandingan nominal (dipakai bersama semua
    // objek)
    private static final double TOLERANCE = 0.001;

    // 2. Instance Fields (state milik masing-masing test case)
    private String orderId;
    private String customerName;
    private double itemPrice;
    private int quantity;
    private double voucherDiscountPercent;
    private String testStatus; // PASS, FAIL, BLOCKED
    private String failureReason;

    // 3. Parameterized Constructor
    public OrderTestCase(String orderId, String customerName, double itemPrice,
            int quantity, double voucherDiscountPercent) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.itemPrice = itemPrice;
        this.quantity = quantity;
        this.voucherDiscountPercent = voucherDiscountPercent;
        this.testStatus = "BLOCKED"; // belum dieksekusi
        this.failureReason = "-"; // default sesuai spesifikasi
    }

    // 4. Behavior Methods
    public double calculateSubtotal() {
        return itemPrice * quantity;
    }

    public double calculateDiscountAmount() {
        return calculateSubtotal() * (voucherDiscountPercent / 100.0);
    }

    public double calculateGrandTotal() {
        return calculateSubtotal() - calculateDiscountAmount();
    }

    public void evaluatePayment(double actualAmountPaid) {
        double expected = calculateGrandTotal();
        double diff = actualAmountPaid - expected;

        if (Math.abs(diff) <= TOLERANCE) {
            this.testStatus = "PASS";
            this.failureReason = "-";
        } else {
            this.testStatus = "FAIL";
            if (diff < 0) {
                this.failureReason = String.format(
                        "Underpaid: kurang Rp %,.2f (Expected Rp %,.2f | Actual Rp %,.2f)",
                        Math.abs(diff), expected, actualAmountPaid);
            } else {
                this.failureReason = String.format(
                        "Overpaid: lebih Rp %,.2f (Expected Rp %,.2f | Actual Rp %,.2f)",
                        diff, expected, actualAmountPaid);
            }
        }
    }

    public boolean isPassed() {
        return "PASS".equals(this.testStatus);
    }

    public void displayRow() {
        System.out.printf("%-13s | %-8s | %,12.2f | %,11.2f | %,12.2f | %-7s | %s\n",
                orderId, customerName, calculateSubtotal(), calculateDiscountAmount(),
                calculateGrandTotal(), testStatus, failureReason);
    }

    // 5. Getters
    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getItemPrice() {
        return itemPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getVoucherDiscountPercent() {
        return voucherDiscountPercent;
    }

    public String getTestStatus() {
        return testStatus;
    }

    public String getFailureReason() {
        return failureReason;
    }
}