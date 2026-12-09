package com.juaracoding.oop;

public class Day6Method {

    public static void main(String[] args) {

        LoginPage loginPage = new LoginPage();
        loginPage.inputUsername("admin");
        loginPage.inputPassword("indonesia");
        loginPage.clickLogin();

        BaseTest baseTest = new BaseTest("crome", "https://app.juaracoding.com/login");
        baseTest.browserName = "firefox";

    }

}
