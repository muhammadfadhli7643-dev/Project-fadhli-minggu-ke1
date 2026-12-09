package com.juaracoding.pom.pages;

import com.juaracoding.pom.driver.WebDriver;

// INHERITANCE: CartPage mewarisi BasePage (mendapat field 'driver')
public class CartPage extends BasePage {

    // ENCAPSULATION: locator dibuat private, test dari luar tidak bisa mengubahnya
    private String itemTitle = "h2.cart-item-title";        // locator judul barang
    private String quantityInput = "input#quantity";        // locator kolom kuantitas
    private String checkoutButton = "button#checkout";      // locator tombol checkout

    // Data mock keranjang (state milik objek ini)
    private double itemPrice = 150000.0;                    // harga satuan barang (simulasi)
    private int quantity = 1;                               // kuantitas awal

    // Constructor: super(driver) memanggil constructor BasePage untuk menyimpan driver
    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Method aksi: mengisi kuantitas barang
    public void setQuantity(int qty) {
        this.quantity = qty;                                 // simpan kuantitas ke state objek
        driver.sendKeys(quantityInput, String.valueOf(qty)); // String.valueOf mengubah int menjadi String
    }

    // Method aksi: klik tombol checkout
    public void clickCheckout() {
        driver.click(checkoutButton);
    }

    // Method non-void: mengembalikan subtotal = harga x kuantitas (dipakai test untuk verifikasi harga)
    public double getSubtotal() {
        return itemPrice * quantity;
    }

    // Wajib di-override karena BasePage punya abstract method isDisplayed()
    @Override
    public boolean isDisplayed() {
        System.out.println("[Verify] Memeriksa apakah Cart Page ditampilkan (" + itemTitle + ") ...");
        return true;                                         // mock: selalu dianggap tampil
    }
}
