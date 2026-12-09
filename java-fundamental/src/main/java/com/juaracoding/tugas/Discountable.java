package com.juaracoding.tugas;

// Interface kontrak untuk objek yang mendukung voucher diskon (ABSTRACTION)
public interface Discountable {
    void applyVoucher(String voucherCode);        // menerapkan kode voucher
    double calculateDiscount(double subtotal);    // menghitung nominal diskon dari subtotal
}
