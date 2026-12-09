package com.juaracoding.pom.driver;

// 'implements' = class ini berjanji mengisi semua method milik interface WebDriver
public class ChromeDriver implements WebDriver {

    @Override                                     // menandai method ini mengisi method dari interface
    public void get(String url) {
        System.out.println("[Chrome] Navigasi ke URL: " + url);
    }

    @Override
    public void sendKeys(String locator, String value) {
        System.out.println("[Chrome] Mengetik '" + value + "' pada elemen [" + locator + "]");
    }

    @Override
    public void click(String locator) {
        System.out.println("[Chrome] Mengklik elemen [" + locator + "]");
    }

    @Override
    public String getText(String locator) {
        return "Mock Text Chrome";                // respons palsu (mock) karena tidak ada browser sungguhan
    }

    @Override
    public void quit() {
        System.out.println("[Chrome] Menutup sesi browser Chrome.");
    }
}
