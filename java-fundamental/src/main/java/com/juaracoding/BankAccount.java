package com.juaracoding;

public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private double balance;
    private static final double MINIMUM_BALANCE = 50000.0; // Static Constant

    public BankAccount(String accountNumber, String accountHolder, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialDeposit;
    }

    public boolean debit(double amount) {
        if (amount == 0) {
            System.out.println("[ERROR] Nominal penarikan harus lebih dari Rp 0.");
            return false;
        }
        if ((this.balance - amount) < MINIMUM_BALANCE) {
            System.out.printf("[REJECTED] Saldo tidak mencukupi! Sisa saldo minimal Rp %,.2f\n", MINIMUM_BALANCE);
            return false;
        }
        this.balance -= amount;
        System.out.printf("[SUCCESS] Debit Rp %,.2f berhasil. Sisa saldo: Rp %,.2f\n",
                amount, this.balance);
        return true;
    }

    public void credit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.printf("[SUCCESS] Setoran Rp %,.2f berhasil. Saldo saat ini: Rp %,.2f\n", amount, this.balance);
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }
}
