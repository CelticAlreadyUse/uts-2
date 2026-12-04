import java.util.Scanner;

public class main {

    static final int[] ID_FILM = {1, 2, 3, 4, 5, 6}; // Array untuk menyimpan ID film
    static final String[] judul = { // Array untuk menyimpan daftar judul film
            "Avengers",
            "Spider-Man",
            "Inside Out",
            "Moana",
            "Batman",
            "3726 MDPL"
    };
    static final String[] GENRE = {"Action", "Action", "Animation", "Animation", "Action", "Horror"}; // Array untuk menyimpan genre film
    static final int[] HARGA = {45000, 40000, 35000, 35000, 45000, 30000}; // Array untuk menyimpan harga film
    static final String[] JADWAL = {"10:00", "13:00", "15:00", "17:00", "19:00", "21:00"}; // Array untuk menyimpan jadwal film

    static final int BARIS = 5; // menentukan jumlah baris kursi ke-5
    static final int KOLOM = 6; // menentukan jumlah baris kursi ke-6
    static final int JUMLAH_KURSI = BARIS * KOLOM; // menghitung total kursi yaitu : 5 x 6 = 30 

    static final boolean[][] TERPESAN = new boolean[judul.length][JUMLAH_KURSI];
    // Array 2 dimensi untuk menyimpan status pemesanan kursi setiap film
    // judul.length menentukan jumlah film yang tersedia
    // JUMLAH_KURSI menentukan jumlah kursi untuk setiap film
    // false berarti kursi belum dipesan, sedangkan true berarti kursi sudah dipesan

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

    static void tampilkanDaftarFilm() {  // Method untuk menampilkan daftar semua film yang tersedia
        for (int film = 0; film < judul.length; film++) { // Perulangan untuk memeriksa setiap film dalam array judul
            tampilkanFilm(film); // Memanggil method tampilkanFilm untuk menampilkan informasi film berdasarkan indeks
        }
    }

    static void tampilkanFilm(int film) {  // Method untuk menampilkan informasi film berdasarkan indeks yang diberikan
        System.out.println(ID_FILM[film] + ". " + judul[film] + " - " + GENRE[film]   // Menampilkan ID, judul, genre, harga tiket, dan jadwal film
                + " - Rp" + HARGA[film] + " - Jadwal: " + JADWAL[film]); // Menampilkan harga tiket film dan jadwal film sesuai indeks
    }

    static void tampilkanKursi(int penayangan, boolean[] pilihan) {
        System.out.println("O = tersedia, X = terpesan, P = pilihan sementara");
        System.out.println("    1 2 3 4 5 6");
        for (int baris = 0; baris < BARIS; baris++) {
            System.out.print((baris + 1) + "   ");
            for (int kolom = 0; kolom < KOLOM; kolom++) {
                int kursi = baris * KOLOM + kolom;
                if (TERPESAN[penayangan][kursi]) {
                    System.out.print("X ");
                } else if (pilihan[kursi]) {
                    System.out.print("P ");
                } else {
                    System.out.print("O ");
                }
            }
            System.out.println();
        }
    }

    static int hitungKursiKosong(int penayangan) {
        int kosong = 0;
        for (int kursi = 0; kursi < JUMLAH_KURSI; kursi++) {
            if (!TERPESAN[penayangan][kursi]) {
                kosong++;
            }
        }
        return kosong;
    }

    static boolean pilihKursi(Scanner input, int penayangan, int jumlah, boolean[] pilihan) {
        int dipilih = 0;
        while (dipilih < jumlah) {
            tampilkanKursi(penayangan, pilihan);
            System.out.println("Pilih kursi " + (dipilih + 1) + " dari " + jumlah + ".");
            int baris = bacaAngka(input, "Baris: ", 1, BARIS);
            if (baris == -1) {
                return false;
            }
            int kolom = bacaAngka(input, "Kolom: ", 1, KOLOM);
            if (kolom == -1) {
                return false;
            }

            int kursi = (baris - 1) * KOLOM + (kolom - 1);
            if (TERPESAN[penayangan][kursi]) {
                System.out.println("Kursi sudah dipesan.");
            } else if (pilihan[kursi]) {
                System.out.println("Kursi sudah dipilih dalam transaksi ini.");
            } else {
                pilihan[kursi] = true;
                dipilih++;
            }
        }
        return true;
    }

    public static int hitungTotal(int harga, int jumlah) {// Method untuk menghitung total harga tiket berdasarkan harga dan jumlah tiket

        return harga * jumlah;// Mengembalikan hasil perkalian harga tiket dengan jumlah tiket
    }

    static void pesanTiket(Scanner input) {
        tampilkanDaftarFilm();
        int id = bacaAngka(input, "Pilih ID film: ", 1, ID_FILM.length);
        if (id == -1) {
            return;
        }

        int film = id - 1;

        int penayangan = film;
        int tersedia = hitungKursiKosong(penayangan);
        if (tersedia == 0) {
            System.out.println("Semua kursi pada penayangan ini sudah dipesan.");
            return;
        }

        int jumlah = bacaAngka(input, "Jumlah tiket: ", 1, tersedia);
        if (jumlah == -1) {
            return;
        }  

        boolean[] pilihan = new boolean[JUMLAH_KURSI];
        if (!pilihKursi(input, penayangan, jumlah, pilihan)) {
            return;
        }

        tampilkanKursi(penayangan, pilihan);
        System.out.println("Film: " + judul[film]);
        System.out.println("Jadwal: " + JADWAL[film]);
        System.out.println("Jumlah tiket: " + jumlah);
        System.out.println("Total harga: Rp" + hitungTotal(HARGA[film], jumlah));
    }
}
