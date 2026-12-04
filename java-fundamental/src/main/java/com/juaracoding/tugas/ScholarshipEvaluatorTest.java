package com.juaracoding.tugas;

import java.util.Scanner;

public class ScholarshipEvaluatorTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================================");
        System.out.println("  JUARACODING SCHOLARSHIP QUALIFICATION ENGINE   ");
        System.out.println("          Bootcamp SQA Automation 2026           ");
        System.out.println("=================================================");

        // 1. Input Data Pendaftar dari Terminal
        System.out.print("1. Masukkan ID Pendaftar (misal: BEASISWA-2026-8801) : ");
        String applicantId = scanner.nextLine();

        System.out.print("2. Masukkan Nama Lengkap Pendaftar                   : ");
        String applicantName = scanner.nextLine();

        System.out.print("3. Masukkan Jenjang Pendidikan (SMK/D3/S1/S2)        : ");
        String educationLevel = scanner.nextLine().trim();

        System.out.print("4. Masukkan Skor Tes Logika (0.0 - 100.0)            : ");
        double logicScore = scanner.nextDouble();

        System.out.print("5. Masukkan Skor Tes Coding Java Dasar (0.0 - 100.0) : ");
        double codingScore = scanner.nextDouble();

        System.out.print("6. Apakah Dokumen Administrasi Lengkap? (true/false) : ");
        boolean hasCompletedDocuments = scanner.nextBoolean();

        System.out.print("7. Masukkan Pengalaman Kerja (Tahun, 0 = Fresh Grad) : ");
        int yearsOfExperience = scanner.nextInt();

        // Validasi rentang skor input menggunakan operator logika && dan ||
        boolean isScoreValid = (logicScore >= 0.0 && logicScore <= 100.0)
                && (codingScore >= 0.0 && codingScore <= 100.0);
        boolean hasInvalidExperience = yearsOfExperience < 0;

        // 2. Kalkulasi Skor Rata-Rata Akhir (Bobot Logika 40% + Coding 60%)
        double weightedScore = (logicScore * 0.40) + (codingScore * 0.60);

        // Penentuan Grade Kelulusan menggunakan if-else
        String grade;
        if (weightedScore >= 85.0) {
            grade = "A (EXCELLENT)";
        } else if (weightedScore >= 75.0 && weightedScore < 85.0) {
            grade = "B (GOOD)";
        } else if (weightedScore >= 65.0 && weightedScore < 75.0) {
            grade = "C (SATISFACTORY)";
        } else {
            grade = "D (UNQUALIFIED)";
        }

        // Perbandingan Teks String Aman untuk Jenjang Pendidikan
        String normalizedEducation;
        if (educationLevel.equalsIgnoreCase("SMK")) {
            normalizedEducation = "SMK";
        } else if (educationLevel.equalsIgnoreCase("D3")) {
            normalizedEducation = "D3";
        } else if (educationLevel.equalsIgnoreCase("S1")) {
            normalizedEducation = "S1";
        } else if (educationLevel.equalsIgnoreCase("S2")) {
            normalizedEducation = "S2";
        } else {
            normalizedEducation = educationLevel.toUpperCase();
        }

        String educationLabel = switch (normalizedEducation) {
            case "SMK" -> "SMK";
            case "D3" -> "D3";
            case "S1" -> "S1";
            case "S2" -> "S2";
            default -> normalizedEducation;
        };

        // 3. Evaluasi Kelayakan Beasiswa
        String eligibilityResult;
        String testStatus;

        if (!isScoreValid || hasInvalidExperience) {
            eligibilityResult = "INVALID_DATA (Skor atau Pengalaman Tidak Valid)";
            testStatus = "BLOCKED [INVALID_INPUT]";
        } else if (!hasCompletedDocuments) {
            eligibilityResult = "REJECTED (Dokumen Administrasi Tidak Lengkap)";
            testStatus = "FAIL [INCOMPLETE_DOCS]";
        } else {
            if (weightedScore >= 85.0 && hasCompletedDocuments) {
                eligibilityResult = "FULL_SCHOLARSHIP_100% (Beasiswa Penuh Bebas Biaya)";
                testStatus = "PASS [QUALIFIED]";
            } else if (weightedScore >= 75.0 && weightedScore < 85.0 && hasCompletedDocuments) {
                if (yearsOfExperience >= 1) {
                    eligibilityResult = "PARTIAL_SCHOLARSHIP_75%";
                    testStatus = "PASS [QUALIFIED]";
                } else {
                    eligibilityResult = "PARTIAL_SCHOLARSHIP_50%";
                    testStatus = "PASS [QUALIFIED]";
                }
            } else {
                eligibilityResult = "REGULAR_ADMISSION (Tidak Mendapatkan Beasiswa)";
                testStatus = "FAIL [UNQUALIFIED]";
            }
        }

        // 4. Format Output Console
        System.out.println("\n=================================================");
        System.out.println("  JUARACODING SCHOLARSHIP QUALIFICATION ENGINE   ");
        System.out.println("          Bootcamp SQA Automation 2026           ");
        System.out.println("=================================================");
        System.out.println("ID Pendaftar       : " + applicantId);
        System.out.println("Nama Lengkap       : " + applicantName);
        System.out.println("Pendidikan Terakhir: " + educationLabel);
        System.out.println("Pengalaman Kerja   : " + yearsOfExperience + " Tahun");
        System.out.println(
                "Dokumen Lengkap    : " + (hasCompletedDocuments ? "Lengkap (TRUE)" : "Tidak Lengkap (FALSE)"));
        System.out.println("-------------------------------------------------");
        System.out.println("Skor Tes Logika    : " + String.format("%.2f", logicScore) + " (Bobot 40%)");
        System.out.println("Skor Tes Coding    : " + String.format("%.2f", codingScore) + " (Bobot 60%)");
        System.out.println("SKOR RATA-RATA     : " + String.format("%.2f", weightedScore));
        System.out.println("GRADE PENCAPAIAN   : " + grade);
        System.out.println("HASIL KELAYAKAN    : " + eligibilityResult);
        System.out.println("STATUS PENGUJIAN   : " + testStatus);
        System.out.println("=================================================");

        scanner.close();
    }
}