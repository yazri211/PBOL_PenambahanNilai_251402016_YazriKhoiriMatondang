import java.util.Arrays;

// Class untuk menyimpan dan mengolah nilai kuis Andi
class NilaiKuis {

    // Menyimpan seluruh nilai kuis di dalam array
    private int[] nilai;

    // Constructor untuk menerima dan menyimpan data nilai kuis
    public NilaiKuis(int[] nilai) {
        // Menyalin array supaya data asli dari luar tidak langsung digunakan
        this.nilai = Arrays.copyOf(nilai, nilai.length);
    }

    // Method untuk menghitung jumlah seluruh nilai
    public int hitungTotal() {

        // Menyiapkan variabel untuk menyimpan hasil penjumlahan
        int total = 0;

        // Mengulang semua nilai yang ada di dalam array
        for (int i = 0; i < nilai.length; i++) {
            // Menambahkan nilai saat ini ke total
            total += nilai[i];
        }

        // Mengembalikan hasil penjumlahan seluruh nilai
        return total;
    }

    // Method untuk menghitung rata-rata nilai kuis
    public double hitungRataRata() {
        // Membagi total nilai dengan jumlah kuis agar mendapatkan rata-rata desimal
        return (double) hitungTotal() / nilai.length;
    }

    // Method untuk mencari nilai tertinggi
    public int cariNilaiTertinggi() {

        // Menganggap nilai pertama sebagai nilai tertinggi sementara
        int tertinggi = nilai[0];

        // Memeriksa semua nilai di dalam array
        for (int i = 0; i < nilai.length; i++) {

            // Mengecek apakah nilai sekarang lebih besar
            if (nilai[i] > tertinggi) {
                // Mengganti nilai tertinggi jika ditemukan nilai yang lebih besar
                tertinggi = nilai[i];
            }
        }

        // Mengembalikan nilai paling tinggi
        return tertinggi;
    }

    // Method untuk mencari nilai terendah
    public int cariNilaiTerendah() {

        // Menganggap nilai pertama sebagai nilai terendah sementara
        int terendah = nilai[0];

        // Memeriksa semua nilai di dalam array
        for (int i = 0; i < nilai.length; i++) {

            // Mengecek apakah nilai sekarang lebih kecil
            if (nilai[i] < terendah) {
                // Mengganti nilai terendah jika ditemukan nilai yang lebih kecil
                terendah = nilai[i];
            }
        }

        // Mengembalikan nilai paling rendah
        return terendah;
    }

    // Method untuk menentukan status kelulusan berdasarkan rata-rata
    public String cekStatus() {

        // Mengecek apakah rata-rata mencapai nilai minimal 70
        if (hitungRataRata() >= 70) {
            // Mengembalikan status lulus jika rata-rata memenuhi syarat
            return "LULUS";
        }

        // Mengembalikan status remedial jika rata-rata kurang dari 70
        return "REMEDIAL";
    }

    // Method untuk menampilkan seluruh nilai kuis
    public void tampilkanNilai() {

        // Mengulang semua nilai yang ada di dalam array
        for (int i = 0; i < nilai.length; i++) {
            // Menampilkan nomor kuis dan nilainya
            System.out.println("Kuis ke-" + (i + 1) + " : " + nilai[i]);
        }
    }
}

// Class utama untuk menjalankan program nilai kuis
public class Soal2 {

    // Method utama untuk menjalankan program
    public static void main(String[] args) {

        // Menyimpan lima nilai kuis Andi ke dalam array
        int[] dataNilai = {70, 85, 90, 60, 75};

        // Membuat objek NilaiKuis dengan mengirimkan array nilai ke constructor
        NilaiKuis kuis = new NilaiKuis(dataNilai);

        // Menampilkan header daftar nilai kuis
        System.out.println("========== DAFTAR NILAI KUIS ==========");

        // Memanggil method untuk menampilkan seluruh nilai
        kuis.tampilkanNilai();

        // Menampilkan header hasil perhitungan
        System.out.println("\n========== HASIL PERHITUNGAN ==========");

        // Menampilkan jumlah seluruh nilai kuis
        System.out.println("Total nilai      : " + kuis.hitungTotal());

        // Menampilkan rata-rata dengan satu angka di belakang koma
        System.out.printf("Rata-rata        : %.1f%n", kuis.hitungRataRata());

        // Menampilkan nilai paling tinggi
        System.out.println("Nilai tertinggi  : " + kuis.cariNilaiTertinggi());

        // Menampilkan nilai paling rendah
        System.out.println("Nilai terendah   : " + kuis.cariNilaiTerendah());

        // Menampilkan status kelulusan Andi
        System.out.println("Status           : " + kuis.cekStatus());

        // Menampilkan garis penutup hasil perhitungan
        System.out.println("=======================================");
    }
}
