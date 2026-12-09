package com.juaracoding.oop;

public class LoginPage {

    // encapsulation
    private String usernameLocator = "#txt-username";
    private String passwordLocator = "#txt-password";
    private String loginButtonLocator = "#txt-login";

    public void inputUsername(String username) {
        if (username == null || username.isBlank()) {
            System.out.println("[warn] input username kosong!");
        }
        System.out.println("Mengetik Username" + username + "pada" + usernameLocator);
    }

    public void inputPassword(String password) {
        if (password == null || password.isBlank()) {
            System.out.println("[warn] input password kosong!");
        }
        System.out.println("Mengetik Password" + password + "pada" + passwordLocator);
    }

    public void clickLogin() {
        System.out.println("Mengklik tombol login pad " + loginButtonLocator);
    }

}
