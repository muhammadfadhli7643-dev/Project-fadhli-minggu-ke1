package com.juaracoding.tugas;

import java.util.Scanner;

public class ShippingCalculatorTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan Jenis Layanan (REGULAR/EXPRESS/SAMEDAY): ");
        String service = scanner.nextLine().trim();

        System.out.print("Masukkan Harga Barang (IDR): ");
        double price = scanner.nextDouble();

        System.out.print("Masukkan Berat Barang (kg): ");
        double weight = scanner.nextDouble();

        System.out.print("Masukkan Jarak Pengiriman (km): ");
        double distance = scanner.nextDouble();

        String normalizedService = service.toUpperCase();
        double ratePerKm = switch (normalizedService) {
            case "REGULAR" -> 1_500.0;
            case "EXPRESS" -> 2_500.0;
            case "SAMEDAY" -> 4_000.0;
            default -> 0.0;
        };

        // Variabel biaya berdasarkan berat barang
        double weightFee;
        if (weight <= 1.0) {
            weightFee = 5_000.0;
        } else if (weight <= 5.0) {
            weightFee = 12_000.0;
        } else {
            weightFee = 25_000.0;
        }

        double distanceFee = distance * ratePerKm;
        double initialShippingCost = weightFee + distanceFee;
        double discountAmount = 0.0;

        if (service.equalsIgnoreCase("REGULAR") && price >= 500_000.0) {
            discountAmount = initialShippingCost * 0.20;
        }

        double shippingCost = initialShippingCost - discountAmount;

        // Variabel status kelayakan pengiriman
        String status;
        if (ratePerKm == 0.0) {
            status = "INVALID_SERVICE";
        } else if (service.equalsIgnoreCase("SAMEDAY") && weight > 10.0) {
            status = "REJECTED (Maksimal Sameday 10 kg)";
        } else if (price <= 0 || weight <= 0 || distance <= 0) {
            status = "INVALID_INPUT";
        } else {
            status = "READY_TO_SHIP";
        }

        double totalPayment = price + shippingCost;

        System.out.println("\n--- RINGKASAN PENGIRIMAN ---");
        System.out.println("Layanan      : " + normalizedService);
        System.out.println("Harga Barang : Rp " + String.format("%,.2f", price));
        System.out.println("Biaya Berat  : Rp " + String.format("%,.2f", weightFee));
        System.out.println("Biaya Jarak  : Rp " + String.format("%,.2f", distanceFee));
        System.out.println("Diskon Ongkir: Rp " + String.format("%,.2f", discountAmount));
        System.out.println("Total Ongkir : Rp " + String.format("%,.2f", shippingCost));
        System.out.println("Total Bayar  : Rp " + String.format("%,.2f", totalPayment));
        System.out.println("Status       : " + status);

        scanner.close();
    }
}