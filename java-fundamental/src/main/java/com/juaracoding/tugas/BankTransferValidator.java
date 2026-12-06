package com.juaracoding.tugas;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BankTransferValidator {
    public static double parseRupiah(String rawNominal) {
        String cleaned = rawNominal.replace("Rp", "")
                .replace(" ", "")
                .replace(".", "")
                .replace(",", ".");
        return Double.parseDouble(cleaned.trim());
    }

    public static double getAdminFee(String transferType) {
        return switch (transferType.toUpperCase()) {
            case "BI-FAST" -> 2_500.0;
            case "REALTIME_ONLINE" -> 6_500.0;
            case "RTGS" -> 30_000.0;
            default -> 0.0;
        };
    }

    public static void main(String[] args) {
        String[] rawTransfers = {
                "TRX: FT20261008-882190 | Waktu: 2026-10-08 09:15:30 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BCA-8830192841 (Siti Rahma) | Nominal: Rp 2.500.000,00 | Tipe: BI-FAST | Status: SUCCESS",
                "TRX: FT20261008-882191 | Waktu: 2026-10-08 11:20:10 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: MANDIRI-1200098124 (Toko Komputer) | Nominal: Rp 14.750.000,00 | Tipe: REALTIME_ONLINE | Status: SUCCESS",
                "TRX: FT20261008-882192 | Waktu: 2026-10-08 14:45:00 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BRI-0209182391 (Andi Wijaya) | Nominal: Rp 500.000,00 | Tipe: BI-FAST | Status: SUCCESS",
                "TRX: FT20261008-882193 | Waktu: 2026-10-08 20:10:45 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BNI-9910293841 (Rina Amelia) | Nominal: Rp 50.000.000,00 | Tipe: RTGS | Status: SUCCESS"
        };

        String regexPattern = "TRX:\\s*(FT\\d{8}-\\d{6})\\s*\\|\\s*Waktu:\\s*(\\d{4}-\\d{2}-\\d{2}\\s+\\d{2}:\\d{2}:\\d{2})\\s*\\|\\s*Rek Asal:\\s*[^|]+\\|\\s*Rek Tujuan:\\s*([^|]+?)\\s*\\|\\s*Nominal:\\s*(Rp\\s*[\\d.,]+)\\s*\\|\\s*Tipe:\\s*(BI-FAST|REALTIME_ONLINE|RTGS)\\s*\\|\\s*Status:\\s*(\\w+)";
        Pattern pattern = Pattern.compile(regexPattern);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalTime rtgsOpenTime = LocalTime.of(8, 0, 0);
        LocalTime rtgsCutoffTime = LocalTime.of(15, 0, 0);

        double totalNetTransfer = 0.0;
        double totalAdminFee = 0.0;
        double grandTotalDebit = 0.0;

        System.out.println(
                "=========================================================================================================================================");
        System.out.println(
                "                             BANK TRANSFER STATEMENT & FEE AUDIT VALIDATOR (QA AUTOMATION)                                             ");
        System.out.println(
                "=========================================================================================================================================");
        System.out.printf("%-17s | %-19s | %-34s | %-15s | %-16s | %-16s | %-26s%n",
                "Kode TRX", "Waktu Transaksi", "Rekening & Nama Tujuan", "Tipe Transfer", "Nominal (Rp)", "Biaya Admin",
                "Status Kliring / Info");
        System.out.println(
                "-----------------------------------------------------------------------------------------------------------------------------------------");

        for (String logEntry : rawTransfers) {
            Matcher matcher = pattern.matcher(logEntry.strip());

            if (matcher.find()) {
                String trxCode = matcher.group(1);
                String timestampRaw = matcher.group(2);
                String destinationAccount = matcher.group(3).strip();
                String nominalRaw = matcher.group(4).strip();
                String transferType = matcher.group(5).strip();
                String trxStatus = matcher.group(6).strip();

                LocalDateTime trxDateTime = LocalDateTime.parse(timestampRaw, formatter);
                LocalTime trxTime = trxDateTime.toLocalTime();

                double nominalAmount = parseRupiah(nominalRaw);
                double adminFee = getAdminFee(transferType);
                double totalDebit = nominalAmount + adminFee;

                String settlementStatus;
                if (transferType.equalsIgnoreCase("RTGS")) {
                    boolean isWithinRtgsHours = !trxTime.isBefore(rtgsOpenTime) && !trxTime.isAfter(rtgsCutoffTime);
                    settlementStatus = isWithinRtgsHours ? "[SAME_DAY_SETTLED]" : "[PENDING_NEXT_DAY_SETTLEMENT]";
                } else {
                    settlementStatus = "[" + trxStatus + "]";
                }

                totalNetTransfer += nominalAmount;
                totalAdminFee += adminFee;
                grandTotalDebit += totalDebit;

                System.out.printf("%-17s | %-19s | %-34s | %-15s | %,16.2f | %,16.2f | %-26s%n",
                        trxCode,
                        trxDateTime.format(formatter),
                        destinationAccount,
                        transferType,
                        nominalAmount,
                        adminFee,
                        settlementStatus);
            } else {
                System.out.println("[WARN] Format payload tidak sesuai Regex: " + logEntry);
            }
        }

        System.out.println(
                "=========================================================================================================================================");
        System.out.println("REKAPITULASI AUDIT MUTASI TRANSFER:");
        System.out.printf("Total Transfer Bersih                      : Rp %,.2f%n", totalNetTransfer);
        System.out.printf("Total Biaya Admin Perbankan                : Rp %,.2f%n", totalAdminFee);
        System.out.printf("Total Pengurangan Saldo Nasabah (Debit)   : Rp %,.2f%n", grandTotalDebit);
        System.out.println(
                "=========================================================================================================================================");
    }
}