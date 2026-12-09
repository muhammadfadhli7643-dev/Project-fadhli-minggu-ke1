package com.juaracoding.pom.tests;

import com.juaracoding.pom.driver.ChromeDriver;
import com.juaracoding.pom.driver.WebDriver;

// Superclass untuk semua test: mengurus setup, teardown, dan pencatatan hasil
public class BaseTest {

    // STATIC FINAL: konstanta, satu nilai tetap untuk semua
    private static final String FRAMEWORK_NAME = "JuaraCoding SQA Automation Engine 2026";

    // STATIC: satu counter bersama untuk seluruh test (bukan per objek)
    public static int totalTestsExecuted = 0;
    public static int totalTestsPassed = 0;
    public static int totalTestsFailed = 0;

    // INSTANCE + protected: milik tiap objek test, bisa dipakai class turunan
    protected WebDriver driver;        // tipe interface -> bisa menampung browser apa pun
    protected String currentBrowser;   // nama browser yang dipakai
    protected String currentUrl;       // URL awal yang dibuka

    // Constructor: menyimpan konfigurasi browser dan URL
    public BaseTest(String browser, String url) {
        this.currentBrowser = browser;
        this.currentUrl = url;
    }

    // Dijalankan sebelum tiap test
    public void setUp() {
        System.out.println("==========================================================");
        System.out.println("[BEFORE METHOD] " + FRAMEWORK_NAME);
        System.out.println("[CONFIG] Browser: " + currentBrowser + " | URL: " + currentUrl);

        // POLYMORPHISM (upcasting): variabel bertipe WebDriver diisi objek ChromeDriver
        this.driver = new ChromeDriver();

        this.driver.get(this.currentUrl);   // buka URL awal
        totalTestsExecuted++;               // tambah counter static bersama
    }

    // Dijalankan setelah tiap test
    public void tearDown() {
        System.out.println("[AFTER METHOD] Membersihkan sesi pengujian ...");
        if (this.driver != null) {          // cek dulu agar tidak NullPointerException
            this.driver.quit();             // tutup browser
        }
        System.out.println("==========================================================\n");
    }

    // Mencatat hasil test ke counter bersama
    public void recordTestResult(boolean isPass, String testId, String scenarioName) {
        if (isPass) {
            totalTestsPassed++;
            System.out.printf(" > HASIL AKHIR: [%s] %s > PASS\n", testId, scenarioName);
        } else {
            totalTestsFailed++;
            System.out.printf(" > HASIL AKHIR: [%s] %s > FAIL\n", testId, scenarioName);
        }
    }

    // Static utility: bisa dipanggil tanpa objek -> BaseTest.printSuiteExecutionReport()
    public static void printSuiteExecutionReport() {
        System.out.println("==========================================================");
        System.out.println("           REKAPITULASI AKHIR PENGUJIAN OTOMASI");
        System.out.println("==========================================================");
        System.out.println("Framework Versi       : " + FRAMEWORK_NAME);
        System.out.println("Total Test Dijalankan : " + totalTestsExecuted);
        System.out.println("Total Test Berhasil   : " + totalTestsPassed);
        System.out.println("Total Test Gagal      : " + totalTestsFailed);
        // (double) = casting agar pembagian desimal; ternary mencegah pembagian dengan 0
        double passRate = (totalTestsExecuted > 0) ? ((double) totalTestsPassed / totalTestsExecuted * 100.0) : 0.0;
        System.out.printf("Tingkat Kelulusan (%%) : %.2f %%\n", passRate);
        System.out.println("Status Deployment     : " + (totalTestsFailed == 0 ? "[APPROVED] Siap Deploy" : "[BLOCKED]"));
        System.out.println("==========================================================");
    }
}
