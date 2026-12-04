package com.juaracoding;

public class Day3PerulangandanArray {

    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            System.out.print(i);
        }

        for (int i = 0; i <= 10; i++) {
            if (i % 2 != 0) {
                System.out.println("Bilangan ganjil: " + i);
            }
        }

        for (int i = 1; i <= 10; i++) {
            System.out.println("Bilangan ganjil: " + i);
            i++;
        }

        // kotak
        int sisi = 10;
        for (int i = 0; i < sisi; i++) {
            for (int j = 0; j < sisi; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // segitiga
        int tinggi = 5;
        for (int i = 1; i <= tinggi; i++) {
            for (int j = 1; j <= i; j++) {
                if (j % 2 == 0) {
                    System.out.print("*");
                } else {
                    System.out.print("*");
                }
            }
            System.out.println();
        }

        for (int i = tinggi; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                if (i % 2 == 0) {
                    System.out.print("*");
                } else {
                    System.out.print("*");
                }
            }
            System.out.println();
        }

        // array, for each
        String[] browserList = { "Chrome", "Firefox", "Edge", "Safari" };
        // Membaca setiap elemen browser dari array browserList
        for (String browser : browserList) {
            System.out.println("Menjalankan Cross-Browser Test pada: " + browser);
        }

        for (int i = 0; i < browserList.length; i++) {
            System.out.println(browserList[i].toUpperCase());
        }

        System.out.println(browserList[1]);

        // while
        int x = 0;
        while (x < 0) {
            System.out.print("x = " + x);
            x++;
        }

        // do while
        int y = 0;
        do {
            System.out.print("y = " + y);
            y++;
        } while (y < 0);

        System.out.println();

        int httpStatusCode;
        int attempt = 0;
        do {
            attempt++;
            System.out.println("Mengirim API Request (Attempt #" + attempt + ")...");
            // Simulasi respons server: sukses 200 pada percobaan ke-2
            httpStatusCode = (attempt == 2) ? 200 : 503;
        } while (httpStatusCode != 200 && attempt < 3);
        System.out.println("retries = " + attempt);
        System.out.println("Status Akhir: " + httpStatusCode);

        for (int i = 0; i < 10; i++) {
            System.out.print(i);
            if (i == 5) {
                break;
            }
        }
    }
}
