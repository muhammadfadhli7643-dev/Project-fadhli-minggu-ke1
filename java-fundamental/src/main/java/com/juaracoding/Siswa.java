package com.juaracoding;

public class Siswa {

    String nama; // NON-STATIC: tiap siswa punya nama sendiri
    static int jumlahSiswa = 0; // STATIC: satu penghitung untuk semua siswa

    // Constructor: jalan otomatis setiap kali ada siswa baru dibuat
    public Siswa(String nama) {
        this.nama = nama;         // isi nama milik siswa ini
        jumlahSiswa++;            // tambah penghitung bersama
    }

    // Method NON-STATIC: butuh objek, karena memakai 'nama' milik objek itu
    void perkenalkan() {
        System.out.println("Halo, nama saya " + nama);
    }

    // Method STATIC: tidak butuh objek, hanya memakai data bersama
    static void cetakJumlah() {
        System.out.println("Jumlah siswa: " + jumlahSiswa);
    }

    public static void main(String[] args) {
        Siswa a = new Siswa("Budi"); // siswa pertama, jumlahSiswa jadi 1
        Siswa b = new Siswa("Siti"); // siswa kedua, jumlahSiswa jadi 2

        a.perkenalkan(); // non-static: dipanggil lewat OBJEK
        b.perkenalkan();

        Siswa.cetakJumlah(); // static: dipanggil lewat NAMA CLASS
    }

}
