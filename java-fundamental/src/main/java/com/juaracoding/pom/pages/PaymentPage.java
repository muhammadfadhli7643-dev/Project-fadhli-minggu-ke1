package com.juaracoding.pom.pages;

import com.juaracoding.pom.driver.WebDriver;

// extends = mewarisi BasePage (IS-A); implements = memenuhi kontrak Discountable (CAN-DO)
// Discountable satu package dengan class ini, jadi tidak perlu di-import
public class PaymentPage extends BasePage implements Discountable {

    // ENCAPSULATION: semua locator private
    private String voucherInput = "input#voucher-code";     // locator kolom kode voucher
    private String applyButton = "button#apply-voucher";    // locator tombol apply voucher
    private String payNowButton = "button#pay-now";         // locator tombol bayar

    // Konstanta voucher: static final = satu nilai tetap untuk semua objek
    private static final String VALID_VOUCHER = "JUARA20";
    private static final double VALID_VOUCHER_PERCENT = 20.0;

    // State: persentase diskon yang sedang aktif (awalnya 0%)
    private double discountPercent = 0.0;

    public PaymentPage(WebDriver driver) {
        super(driver);                                      // teruskan driver ke BasePage
    }

    // Implementasi method dari interface Discountable
    @Override
    public void applyVoucher(String voucherCode) {
        driver.sendKeys(voucherInput, voucherCode);         // ketik kode voucher
        driver.click(applyButton);                          // klik tombol apply

        if (VALID_VOUCHER.equals(voucherCode)) {            // jika kode "JUARA20"
            this.discountPercent = VALID_VOUCHER_PERCENT;   // diskon 20%
            System.out.println("[Voucher] Kode " + voucherCode + " valid, diskon " + discountPercent + "%");
        } else {                                            // jika kode lain
            this.discountPercent = 0.0;                     // diskon 0%
            System.out.println("[Voucher] Kode " + voucherCode + " tidak dikenal, diskon 0%");
        }
    }

    // Implementasi method dari interface Discountable: hitung nominal potongan
    @Override
    public double calculateDiscount(double subtotal) {
        return subtotal * (discountPercent / 100.0);        // .0 agar pembagian desimal
    }

    // Method aksi: klik bayar sesuai nominal akhir
    public void processPayment(double finalAmount) {
        driver.click(payNowButton);
        System.out.printf("[Payment] Pembayaran diproses: Rp %,.2f\n", finalAmount);
    }

    @Override
    public boolean isDisplayed() {
        System.out.println("[Verify] Memeriksa apakah Payment Page ditampilkan ...");
        return true;
    }
}
