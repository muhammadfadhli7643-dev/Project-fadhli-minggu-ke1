package com.juaracoding.pom.pages;

import com.juaracoding.pom.driver.WebDriver;      // WebDriver ada di package lain, jadi harus di-import

// Abstract class: induk semua Page Object; tidak bisa dibuat objeknya langsung dengan 'new BasePage()'
public abstract class BasePage {

    // protected = bisa diakses class ini dan class turunannya
    // Tipenya interface WebDriver, jadi bisa menampung browser apa pun (POLYMORPHISM)
    protected WebDriver driver;

    // Constructor: menerima driver dari luar lalu menyimpannya
    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    // Abstract method: tanpa isi; WAJIB di-override oleh setiap page turunan
    public abstract boolean isDisplayed();
}
