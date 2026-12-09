package com.juaracoding.pom.driver;

// Interface kontrak driver: hanya berisi "apa yang bisa dilakukan", tanpa isi (ABSTRACTION)
public interface WebDriver {
    void get(String url);                         // buka sebuah URL
    void sendKeys(String locator, String value);  // ketik teks ke elemen
    void click(String locator);                   // klik elemen
    String getText(String locator);               // ambil teks dari elemen
    void quit();                                  // tutup browser
}
