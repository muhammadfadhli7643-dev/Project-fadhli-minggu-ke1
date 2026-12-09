package com.juaracoding.pom.tests;

import com.juaracoding.pom.pages.CartPage;
import com.juaracoding.pom.pages.PaymentPage;

// INHERITANCE: CheckoutTest mewarisi BaseTest (satu package, jadi tidak perlu import BaseTest)
public class CheckoutTest extends BaseTest {

    private static final double TOLERANCE = 0.001;          // toleransi perbandingan nominal double

    public CheckoutTest() {
        // super(...) memanggil constructor BaseTest: browser Chrome, URL halaman keranjang
        super("CHROME", "https://shop.juaracoding.com/cart");
    }

    // Test: alur checkout dengan voucher JUARA20 (diskon 20%)
    public void testCheckoutWithValidVoucher() {
        setUp();                                            // method warisan dari BaseTest
        System.out.println(" > EKSEKUSI: TC-CHK-01 (Checkout dengan voucher JUARA20)");

        // Langkah 1: buka Cart Page, input kuantitas 2, lalu checkout
        CartPage cartPage = new CartPage(driver);           // 'driver' warisan dari BaseTest
        cartPage.setQuantity(2);
        double subtotal = cartPage.getSubtotal();           // 150.000 x 2 = 300.000
        cartPage.clickCheckout();

        // Langkah 2: pindah ke Payment Page, terapkan voucher
        PaymentPage paymentPage = new PaymentPage(driver);
        paymentPage.applyVoucher("JUARA20");

        // Langkah 3: verifikasi harga terpotong
        double discount = paymentPage.calculateDiscount(subtotal);   // 20% x 300.000 = 60.000
        double finalAmount = subtotal - discount;                    // 300.000 - 60.000 = 240.000
        double expectedFinal = subtotal * 0.8;                       // nilai harapan: 240.000
        boolean priceCorrect = Math.abs(finalAmount - expectedFinal) <= TOLERANCE;
        boolean isPass = paymentPage.isDisplayed() && discount > 0 && priceCorrect;

        System.out.printf("[Verify] Subtotal Rp %,.2f | Diskon Rp %,.2f | Total Bayar Rp %,.2f\n",
                subtotal, discount, finalAmount);

        // Langkah 4: klik bayar, lalu cetak status
        paymentPage.processPayment(finalAmount);
        recordTestResult(isPass, "TC-CHK-01", "Checkout dengan voucher JUARA20");
        System.out.println(isPass ? "[PASS] Voucher JUARA20 memotong harga dengan benar" : "[FAIL] Harga tidak sesuai");

        tearDown();                                         // method warisan dari BaseTest
    }

    // Titik masuk program: jalankan test lalu cetak rekap
    public static void main(String[] args) {
        CheckoutTest test = new CheckoutTest();             // buat objek test
        test.testCheckoutWithValidVoucher();                // jalankan test
        BaseTest.printSuiteExecutionReport();               // static: dipanggil lewat nama class
    }
}
