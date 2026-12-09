package com.juaracoding.pom.pages;

// Interface kontrak untuk halaman yang mendukung voucher diskon (ABSTRACTION)
public interface Discountable {
    void applyVoucher(String voucherCode);        // menerapkan kode voucher
    double calculateDiscount(double subtotal);    // menghitung nominal diskon dari subtotal
}
