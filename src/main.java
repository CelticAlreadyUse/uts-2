import java.util.Scanner;

public class main {
    // Indeks yang sama pada semua array merujuk pada film yang sama.
    static final int[] ID_FILM = {1, 2, 3, 4, 5, 6};// Array untuk menyimpan ID film
    static final String[] judul = {// Array untuk menyimpan daftar judul film
            "Avengers",
            "Spider-Man",
            "Inside Out",
            "Moana",
            "Batman",
            "3726 MDPL"
    };
    static final String[] GENRE = {"Action", "Action", "Animation", "Animation", "Action", "Horror"};// Array untuk menyimpan genre film
    static final int[] HARGA = {45000, 40000, 35000, 35000, 45000, 30000};// Array untuk menyimpan harga film
    static final String[] JADWAL = {"10:00", "13:00", "15:00", "17:00", "19:00", "21:00"};// Array untuk menyimpan jadwal film

    /*
     * Tujuan: menjalankan menu bioskop.
     * Materi: Scanner, do-while, dan switch.
     * Parameter: args adalah argumen terminal yang tidak digunakan.
     * Return: tidak ada.
     * Cara kerja: baca pilihan, jalankan fitur terkait, lalu kembali ke menu.
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int menu;
        do {
            System.out.println("\n=== Bioskop ===");
            System.out.println("1. Lihat daftar film");
            System.out.println("2. Pesan tiket");
            System.out.println("3. Lihat riwayat pemesanan");
            System.out.println("4. Keluar");
            menu = bacaAngka(input, "Pilih menu: ", 1, 4);
            switch (menu) {
                case 1:
                    tampilkanDaftarFilm();
                    break;
                case 2:
                    pesanTiket(input);
                    break;
                case 3:
                    System.out.println("Fitur riwayat pemesanan belum tersedia.");
                    break;
            }
        } while (menu != 4 && menu != -1);

        System.out.println("Terima kasih.");
        input.close();
    }

    /*
     * Tujuan: membaca bilangan bulat dalam rentang yang diizinkan.
     * Materi: Scanner, String, for, while, operator, dan if.
     * Parameter: input pembaca terminal, pesan petunjuk, min dan max batas inklusif.
     * Return: angka valid atau -1 jika input berakhir.
     * Cara kerja: baca satu baris, periksa setiap digit, lalu ulangi jika nilainya tidak valid.
     */

    static int bacaAngka(Scanner input, String pesan, int min, int max) {
        while (true) {
            System.out.print(pesan);
            if (!input.hasNextLine()) {
                return -1;
            }

            String teks = input.nextLine().trim();
            int angka = 0;
            boolean valid = !teks.isEmpty();
            for (int i = 0; i < teks.length() && valid; i++) {
                int digit = teks.charAt(i) - '0';
                // Periksa batas int sebelum perkalian agar angka besar tidak meluap.
                if (digit < 0 || digit > 9 || angka > (Integer.MAX_VALUE - digit) / 10) {
                    valid = false;
                } else {
                    angka = angka * 10 + digit;
                }
            }
            if (valid && angka >= min && angka <= max) {
                return angka;
            }
            System.out.println("Masukkan angka " + min + " sampai " + max + ".");
        }


    }

    /*
     * Tujuan: menampilkan semua film dan jadwalnya.
     * Materi: array dan for.
     * Parameter: tidak ada.
     * Return: tidak ada.
     * Cara kerja: kirim setiap indeks film ke method tampilkanFilm.
     */
    static void tampilkanDaftarFilm() {
        for (int film = 0; film < judul.length; film++) {
            tampilkanFilm(film);
        }
    }

    /*
     * Tujuan: menampilkan informasi satu film.
     * Materi: array dan penggabungan String.
     * Parameter: film adalah indeks film.
     * Return: tidak ada.
     * Cara kerja: baca judul, genre, harga, dan jadwal pada indeks yang sama.
     */
    static void tampilkanFilm(int film) {
        System.out.println(ID_FILM[film] + ". " + judul[film] + " - " + GENRE[film]
                + " - Rp" + HARGA[film] + " - Jadwal: " + JADWAL[film]);
    }

    /*
     * Tujuan: menghitung total harga tiket.
     * Materi: perkalian dan tipe data int.
     * Parameter: harga per tiket dan jumlah tiket.
     * Return: total harga dalam rupiah.
     * Cara kerja: kalikan harga dengan jumlah.
     */
    public static int hitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    /*
     * Tujuan: memilih film dan menampilkan total harga tiket.
     * Materi: Scanner, array, percabangan, dan aritmatika.
     * Parameter: input adalah pembaca terminal yang dipakai menu.
     * Return: tidak ada.
     * Cara kerja: baca ID film dan jumlah tiket, lalu hitung dan cetak total.
     */
    static void pesanTiket(Scanner input) {
        tampilkanDaftarFilm();
        int id = bacaAngka(input, "Pilih ID film: ", 1, ID_FILM.length);
        if (id == -1) {
            return;
        }

        // Nomor pilihan dimulai dari 1 dan indeks array dimulai dari 0.
        int film = id - 1;
        // Batasi jumlah agar hasil perkalian tetap muat dalam int.
        int jumlah = bacaAngka(input, "Jumlah tiket: ", 1, Integer.MAX_VALUE / HARGA[film]);
        if (jumlah == -1) {
            return;
        }

        System.out.println("Film: " + judul[film]);
        System.out.println("Jadwal: " + JADWAL[film]);
        System.out.println("Jumlah tiket: " + jumlah);
        System.out.println("Total harga: Rp" + hitungTotal(HARGA[film], jumlah));
    }
}
