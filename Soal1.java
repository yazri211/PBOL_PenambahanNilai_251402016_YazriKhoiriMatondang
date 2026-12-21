
import java.util.Scanner;
import java.text.NumberFormat;
import java.util.Locale;

// Class untuk menyimpan harga dan proses perhitungan pembelian
class WarungKopi {

    // Menyimpan harga kopi
    private int hargaKopi;

    // Menyimpan harga teh
    private int hargaTeh;

    // Constructor untuk menentukan harga awal
    public WarungKopi() {
        hargaKopi = 5000;
        hargaTeh = 3000;
    }

    // Menghitung total harga kopi dan teh
    public int hitungTotal(int jumlahKopi, int jumlahTeh) {
        return (jumlahKopi * hargaKopi) + (jumlahTeh * hargaTeh);
    }

    // Menghitung diskon 10% jika total belanja minimal Rp50.000
    public int hitungDiskon(int totalHarga) {
        if (totalHarga >= 50000) {
            return totalHarga * 10 / 100;
        }

        return 0;
    }

    // Menghitung total pembayaran setelah dikurangi diskon
    public int hitungBayar(int totalHarga, int diskon) {
        return totalHarga - diskon;
    }

    // Menghitung subtotal pembelian kopi
    public int hitungSubtotalKopi(int jumlahKopi) {
        return jumlahKopi * hargaKopi;
    }

    // Menghitung subtotal pembelian teh
    public int hitungSubtotalTeh(int jumlahTeh) {
        return jumlahTeh * hargaTeh;
    }
}

// Class utama untuk menjalankan program
public class Soal1 {

    // Membuat Scanner untuk membaca input pengguna
    static Scanner input = new Scanner(System.in);

    // Membuat format mata uang Rupiah
    static NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    // Method untuk meminta jumlah barang dan memvalidasi input
    public static int inputJumlah(String pesan) {

        // Menyimpan angka yang dimasukkan pengguna
        int jumlah;

        // Mengulang input sampai pengguna memasukkan angka yang benar
        while (true) {

            // Menampilkan pesan input
            System.out.print(pesan);

            // Memastikan input yang dimasukkan berupa angka
            if (input.hasNextInt()) {

                // Membaca angka yang dimasukkan
                jumlah = input.nextInt();

                // Memastikan jumlah tidak boleh negatif
                if (jumlah >= 0) {
                    return jumlah;
                }

                // Menampilkan pesan jika angka negatif
                System.out.println("Jumlah tidak boleh negatif!");
            } else {

                // Menghapus input yang salah
                input.next();

                // Menampilkan pesan jika input bukan angka
                System.out.println("Input harus berupa angka!");
            }
        }
    }

    // Method untuk menjalankan proses pembelian
    public static void prosesPembelian(WarungKopi warung) {


        // Meminta jumlah kopi yang dibeli
        int jumlahKopi = inputJumlah("Jumlah kopi (Rp5.000): ");

        // Meminta jumlah teh yang dibeli
        int jumlahTeh = inputJumlah("Jumlah teh (Rp3.000): ");

        // Menghitung subtotal pembelian kopi
        int subtotalKopi = warung.hitungSubtotalKopi(jumlahKopi);

        // Menghitung subtotal pembelian teh
        int subtotalTeh = warung.hitungSubtotalTeh(jumlahTeh);

        // Menghitung total harga seluruh pembelian
        int totalHarga = warung.hitungTotal(jumlahKopi, jumlahTeh);

        // Menghitung diskon berdasarkan total harga
        int diskon = warung.hitungDiskon(totalHarga);

        // Menghitung jumlah yang harus dibayar
        int totalBayar = warung.hitungBayar(totalHarga, diskon);

        // Menampilkan bagian detail pembelian
        System.out.println("\nDETAIL PEMBELIAN");
        System.out.println("----------------------------------------");

        // Menampilkan judul kolom barang
        System.out.printf("%-14s %5s %15s%n", "Nama Barang", "Qty", "Subtotal");

        // Menampilkan garis pemisah
        System.out.println("----------------------------------------");

        // Menampilkan jumlah dan subtotal kopi
        System.out.printf("%-14s %5d %15s%n", "Kopi", jumlahKopi, rupiah.format(subtotalKopi));

        // Menampilkan jumlah dan subtotal teh
        System.out.printf("%-14s %5d %15s%n", "Teh", jumlahTeh, rupiah.format(subtotalTeh));

        // Menampilkan garis pemisah
        System.out.println("----------------------------------------");

        // Menampilkan total harga sebelum diskon
        System.out.printf("%-20s %17s%n", "Total Harga", rupiah.format(totalHarga));

        // Menampilkan jumlah diskon
        System.out.printf("%-20s %17s%n", "Diskon 10%", "-" + rupiah.format(diskon));

        // Menampilkan garis pemisah
        System.out.println("----------------------------------------");

        // Menampilkan total pembayaran setelah diskon
        System.out.printf("%-20s %17s%n", "TOTAL BAYAR", rupiah.format(totalBayar));

        // Menampilkan garis penutup
        System.out.println("========================================");
    }

    // Method main sebagai awal program dijalankan
    public static void main(String[] args) {

        // Mengatur agar Rupiah tidak menampilkan angka desimal
        rupiah.setMaximumFractionDigits(0);

        // Mengatur agar Rupiah tidak menampilkan angka di belakang koma
        rupiah.setMinimumFractionDigits(0);

        // Membuat objek WarungKopi
        WarungKopi warung = new WarungKopi();

        // Menyimpan pilihan menu pengguna
        int pilihan;

        // Mengulang menu selama pengguna belum memilih keluar
        do {

            // Menampilkan menu utama
            System.out.println("\n========================================");
            System.out.println("           WARUNG KOPI BU SARI");
            System.out.println("========================================");
            System.out.println("1. Pembelian");
            System.out.println("2. Keluar");
            System.out.println("========================================");

            // Meminta pilihan menu dari pengguna
            System.out.print("Pilih menu: ");

            // Memastikan pilihan berupa angka
            if (input.hasNextInt()) {

                // Membaca pilihan pengguna
                pilihan = input.nextInt();

                // Menjalankan proses pembelian jika memilih menu 1
                if (pilihan == 1) {
                    prosesPembelian(warung);
                }

                // Mengakhiri program jika memilih menu 2
                else if (pilihan == 2) {
                    System.out.println("Program selesai.");
                }

                // Menampilkan pesan jika pilihan tidak tersedia
                else {
                    System.out.println("Pilihan tidak tersedia!");
                }

            } else {

                // Menghapus input yang bukan angka
                input.next();

                // Menampilkan pesan kesalahan
                System.out.println("Masukkan pilihan berupa angka!");

                // Mengatur pilihan agar perulangan tetap berjalan
                pilihan = 0;
            }

        // Mengulang menu selama pilihan bukan 2
        } while (pilihan != 2);

        // Menutup Scanner setelah program selesai
        input.close();
    }
}
