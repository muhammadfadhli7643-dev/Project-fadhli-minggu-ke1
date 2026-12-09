package com.juaracoding.tugas;

public class OrderTestRunner {

    public static void main(String[] args) {

        // 1. Buat 4 objek OrderTestCase (Array of Objects)
        OrderTestCase[] orderSuite = {
                new OrderTestCase("ORD-2026-001", "Budi", 150000.0, 2, 0.0), // Skenario 1
                new OrderTestCase("ORD-2026-002", "Siti", 75000.0, 3, 0.0), // Skenario 2
                new OrderTestCase("ORD-2026-003", "Andi", 200000.0, 2, 20.0), // Skenario 3 (voucher 20%)
                new OrderTestCase("ORD-2026-004", "Dewi", 120000.0, 1, 10.0) // Skenario 4
        };

        // Nominal yang benar-benar dibayarkan pada tiap skenario
        double[] actualPayments = {
                300000.0, // S1: pas sesuai total -> PASS
                200000.0, // S2: kurang dari 225.000 -> FAIL (Underpaid)
                320000.0, // S3: 400.000 - diskon 20% -> PASS
                120000.0 // S4: lebih dari 108.000 -> FAIL (Overpaid)
        };

        // 2. Simulasi eksekusi pengujian
        for (int i = 0; i < orderSuite.length; i++) {
            orderSuite[i].evaluatePayment(actualPayments[i]);
        }

        // 3. Tampilkan tabel rincian
        String line = "=".repeat(135);
        System.out.println(line);
        System.out.println("                         E-COMMERCE AUTOMATED ORDER TRACKING REPORT");
        System.out.println(line);
        System.out.printf("%-13s | %-8s | %12s | %11s | %12s | %-7s | %s\n",
                "Order ID", "Customer", "Subtotal", "Diskon", "Grand Total", "Status", "Failure Reason");
        System.out.println("-".repeat(135));

        int totalPass = 0;
        int totalFail = 0;
        double totalNetRevenue = 0;

        for (OrderTestCase order : orderSuite) {
            order.displayRow();
            totalNetRevenue += order.calculateGrandTotal();
            if (order.isPassed()) {
                totalPass++;
            } else {
                totalFail++;
            }
        }

        // 4. Metrik rekapitulasi
        double passRate = (double) totalPass / orderSuite.length * 100;

        System.out.println(line);
        System.out.println("METRIK KUALITAS PENGUJIAN:");
        System.out.printf("Total Omzet Transaksi Bersih : Rp %,.2f\n", totalNetRevenue);
        System.out.println("Total Test Executed          : " + orderSuite.length);
        System.out
                .println("Passed Cases                 : " + totalPass + " (" + String.format("%.1f", passRate) + "%)");
        System.out.println("Failed Cases                 : " + totalFail);
        System.out.println("Suite Verdict                : "
                + (totalFail == 0 ? "[PASS - READY TO DEPLOY]" : "[FAIL - PIPELINE BLOCKED]"));
        System.out.println(line);
    }
}
