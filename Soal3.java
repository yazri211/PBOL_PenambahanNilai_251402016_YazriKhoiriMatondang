
import java.text.NumberFormat;
import java.util.Locale;

// Class untuk mengatur tarif dan perhitungan biaya parkir
class Parkir {

    // Menyimpan tarif parkir untuk jam pertama
    private int tarifAwal;

    // Menyimpan tarif parkir untuk setiap jam berikutnya
    private int tarifBerikutnya;

    // Menyimpan batas maksimal biaya parkir dalam satu hari
    private int biayaMaksimal;

    // Constructor untuk menentukan semua tarif parkir
    public Parkir() {

        // Menentukan tarif jam pertama sebesar Rp3.000
        tarifAwal = 3000;

        // Menentukan tarif jam berikutnya sebesar Rp2.000
        tarifBerikutnya = 2000;

        // Menentukan biaya parkir maksimal sebesar Rp15.000
        biayaMaksimal = 15000;
    }

    // Method untuk menghitung biaya parkir berdasarkan lama parkir
    public int hitungBiaya(int jam) {

        // Menyiapkan variabel untuk menyimpan hasil biaya parkir
        int biaya;

        // Mengecek apakah kendaraan parkir selama satu jam atau kurang
        if (jam <= 1) {

            // Menggunakan tarif jam pertama sebesar Rp3.000
            biaya = tarifAwal;

        } else {

            // Menghitung tarif jam pertama ditambah jam berikutnya
            biaya = tarifAwal + ((jam - 1) * tarifBerikutnya);
        }

        // Mengecek apakah biaya parkir melebihi batas maksimal
        if (biaya > biayaMaksimal) {

            // Membatasi biaya parkir supaya tidak lebih dari Rp15.000
            biaya = biayaMaksimal;
        }

        // Mengembalikan hasil perhitungan biaya parkir
        return biaya;
    }
}

// Class utama untuk menjalankan program parkir
public class Soal3 {

    // Mengatur format angka agar tampil sebagai Rupiah
    static NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    // Method utama untuk menjalankan program
    public static void main(String[] args) {

        // Menghilangkan angka desimal pada format Rupiah
        rupiah.setMaximumFractionDigits(0);

        // Mengatur agar tidak ada angka di belakang koma
        rupiah.setMinimumFractionDigits(0);

        // Membuat objek Parkir untuk menggunakan aturan tarif parkir
        Parkir parkir = new Parkir();

        // Menyimpan lama parkir untuk tiga motor
        int[] jamParkir = {1, 4, 10};

        // Menyimpan hasil biaya parkir untuk tiga motor
        int[] biayaParkir = new int[3];

        // Menyiapkan variabel untuk menyimpan total pendapatan
        int totalPendapatan = 0;

        // Mengulang perhitungan biaya parkir untuk setiap motor
        for (int i = 0; i < jamParkir.length; i++) {

            // Menghitung biaya parkir menggunakan method hitungBiaya
            biayaParkir[i] = parkir.hitungBiaya(jamParkir[i]);

            // Menambahkan biaya parkir ke total pendapatan
            totalPendapatan += biayaParkir[i];
        }

        // Menampilkan header hasil perhitungan parkir
        System.out.println("========== HASIL PARKIR ==========");

        // Mengulang untuk menampilkan hasil setiap motor
        for (int i = 0; i < jamParkir.length; i++) {

            // Menampilkan nomor motor, lama parkir, dan biaya parkir
            System.out.println("Motor " + (i + 1) + " (" + jamParkir[i] + " jam) : " + rupiah.format(biayaParkir[i]));
        }

        // Menampilkan garis pemisah
        System.out.println("----------------------------------");

        // Menampilkan total pendapatan dari ketiga motor
        System.out.println("Total pendapatan : " + rupiah.format(totalPendapatan));

        // Menampilkan garis penutup
        System.out.println("==================================");
    }
}
