package com.juaracoding;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Day4 {
    public static void main(String[] args) {

        StringBuilder testLog = new StringBuilder();

        testLog.append("[INFO] Step 1: Buka Halaman Checkout\n");
        testLog.append("[INFO] Step 2: Input Data Pengiriman\n");
        testLog.append("[INFO] Step 3: Klik Tombol Bayar Sekarang\n");

        String finalLog = testLog.toString();
        System.out.println(finalLog);

        // 1. Menghilangkan spasi liar dari teks UI
        String rawHeader = "   Selamat Datang di Portal Pembayaran \n  ";
        String cleanHeader = rawHeader.strip(); // Rekomendasi Java 11+ (mendukungunicode whitespace)
        System.out.println("Clean Header: [" + cleanHeader + "]");

        // 2. Substring untuk mengambil Nomor Invoice
        String invoiceText = "Nomor Transaksi: INV-202610-8891 (Telah Dibayar)";
        int startIndex = invoiceText.indexOf("INV-");
        int endIndex = invoiceText.indexOf(" (");
        System.out.println("Start Index = " + startIndex);
        System.out.println("End Index = " + endIndex);
        String invoiceId = invoiceText.substring(startIndex, endIndex);
        System.out.println("Extracted Invoice ID: " + invoiceId);

        // 3. Split Data Respons CSV
        String csvRow = "TC-101;UserCheckout;PASS;245ms";
        String[] columns = csvRow.split(";");
        System.out.println("Test ID   : " + columns[0]);
        System.out.println("Test Name : " + columns[1]);
        System.out.println("Status    : " + columns[2]);
        System.out.println("Duration  : " + columns[3]);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String voucherExpiryText = "15-12-2026"; // Format: dd-MM-yyyy
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate expiryDate = LocalDate.parse(voucherExpiryText, formatter);
        LocalDate today = LocalDate.now(); // Misal: 2026-10-08
        System.out.println("Tanggal Hari Ini     : " + today);
        System.out.println("Masa Berlaku Voucher : " + expiryDate);
        // Validasi Expiry
        if (today.isBefore(expiryDate) || today.isEqual(expiryDate)) {
            long remainingDays = ChronoUnit.DAYS.between(today, expiryDate);
            System.out.println("Status Voucher       : [VALID] Sisa masa aktif: " +
                    remainingDays + " hari.");
        } else {
            System.out.println("Status Voucher       : kedaluwarsa!");
        }
    }

}
