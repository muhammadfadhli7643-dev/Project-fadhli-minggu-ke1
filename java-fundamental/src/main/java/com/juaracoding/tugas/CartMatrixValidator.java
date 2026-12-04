package com.juaracoding.tugas;

public class CartMatrixValidator {
    public static void main(String[] args) {

        // Dataset Item Belanja dalam Array 2D
        String[][] matriksKeranjang = {
                { "Laptop Asus SDET", "14500000.0", "1", "true" },
                { "Mechanical Keyboard", "850000.0", "2", "true" },
                { "Mouse Wireless", "250000.0", "2", "true" },
                { "USB-C Hub", "350000.0", "1", "false" },
                { "Monitor 24 Inch", "2100000.0", "1", "true" }
        };

        int percobaanUlang = 0;
        int batasPercobaan = 2;
        boolean singkronisasi = false;

        System.out.println("=================================================");
        System.out.println("     VALIDATOR KERANJANG & DISKON E-COMMERCE     ");
        System.out.println("          Bootcamp SQA Automation 2026           ");
        System.out.println("=================================================");

        while (!singkronisasi && percobaanUlang < batasPercobaan) {
            percobaanUlang++;
            if (percobaanUlang == batasPercobaan) {
                singkronisasi = true;
                System.out
                        .println("[SINKRON] Sinkronisasi data stok berhasil pada percobaan ke-" + percobaanUlang + ".");
            } else {
                System.out.println("[SINKRON] Menunggu sinkronisasi stok (percobaan ke-" + percobaanUlang + ")...");
            }
        }

        double totalBelanjaBersih = 0.0;
        double hargaBarangTermahal = 0.0;
        String namaBarangTermahal = "-";
        int jumlahBarangDibeli = 0;
        int jumlahStokKosong = 0;
        String[] daftarBarangLolos = new String[matriksKeranjang.length];

        System.out.println("\nLog Evaluasi Keranjang Belanja:");

        // Iterasi baris Array 2D menggunakan for loop & kontrol continue saat stok
        // habis atau data tidak valid
        for (int baris = 0; baris < matriksKeranjang.length; baris++) {
            String namaBarang = matriksKeranjang[baris][0];
            double hargaSatuan = Double.parseDouble(matriksKeranjang[baris][1]);
            int jumlahBeli = Integer.parseInt(matriksKeranjang[baris][2]);
            boolean tersediaStok = Boolean.parseBoolean(matriksKeranjang[baris][3]);

            if (!tersediaStok) {
                jumlahStokKosong++;
                System.out.println("Peringatan: " + namaBarang + " Stok Kosong!");
                continue;
            }

            if (jumlahBeli <= 0 || hargaSatuan < 0) {
                System.out.println("Peringatan: " + namaBarang + " memiliki data jumlah atau harga tidak valid!");
                continue;
            }

            double subtotal = hargaSatuan * jumlahBeli;
            totalBelanjaBersih += subtotal;
            daftarBarangLolos[jumlahBarangDibeli] = namaBarang + " (" + jumlahBeli + "x)";
            jumlahBarangDibeli++;

            if (hargaSatuan > hargaBarangTermahal) {
                hargaBarangTermahal = hargaSatuan;
                namaBarangTermahal = namaBarang;
            }

            System.out.println("  [OK] " + namaBarang + " (" + jumlahBeli + "x) -> Subtotal: Rp "
                    + String.format("%,.2f", subtotal));
        }

        double nominalDiskon = 0.0;
        String labelVoucher = "Tidak Ada Voucher";

        if (totalBelanjaBersih >= 10_000_000.0) {
            nominalDiskon = Math.min(totalBelanjaBersih * 0.10, 1_500_000.0);
            labelVoucher = "Voucher 10% (Maks. Rp 1.500.000)";
        } else if (totalBelanjaBersih >= 5_000_000.0) {
            nominalDiskon = totalBelanjaBersih * 0.05;
            labelVoucher = "Voucher 5%";
        }

        double subtotalSetelahDiskon = totalBelanjaBersih - nominalDiskon;
        double pajakPpn = subtotalSetelahDiskon * 0.11;
        double totalPembayaranAkhir = subtotalSetelahDiskon + pajakPpn;
        double rasioTersedia = ((double) jumlahBarangDibeli / matriksKeranjang.length) * 100.0;
        String statusCheckout = (jumlahBarangDibeli > 0) ? "SIAP_CHECKOUT [LULUS]" : "KERANJANG_KOSONG [GAGAL]";

        System.out.println("\n=================================================");
        System.out.println("         STRUK RINCIAN PENGUJIAN KERANJANG       ");
        System.out.println("=================================================");
        System.out.println("Total Item Data      : " + matriksKeranjang.length + " item");
        System.out.println("Item Berhasil Dibeli : " + jumlahBarangDibeli + " item ("
                + String.format("%.1f", rasioTersedia) + "%)");
        System.out.println("Item Stok Kosong     : " + jumlahStokKosong + " item");
        System.out.println("Barang Paling Mahal  : " + namaBarangTermahal
                + (jumlahBarangDibeli > 0 ? " (Rp " + String.format("%,.2f", hargaBarangTermahal) + ")" : ""));

        System.out.println("Daftar Item Lolos    :");
        for (String barangLolos : daftarBarangLolos) {
            if (barangLolos == null) {
                break;
            }
            System.out.println("  - " + barangLolos);
        }

        System.out.println("-------------------------------------------------");
        System.out.println("Total Belanja Bersih : Rp " + String.format("%,.2f", totalBelanjaBersih));
        System.out.println("Promo / Voucher      : " + labelVoucher);
        System.out.println("Potongan Diskon      : Rp " + String.format("%,.2f", nominalDiskon));
        System.out.println("Setelah Diskon       : Rp " + String.format("%,.2f", subtotalSetelahDiskon));
        System.out.println("PPN (11%)            : Rp " + String.format("%,.2f", pajakPpn));
        System.out.println("Total Akhir Bayar    : Rp " + String.format("%,.2f", totalPembayaranAkhir));
        System.out.println("Status Checkout      : " + statusCheckout);
        System.out.println("=================================================");
    }
}