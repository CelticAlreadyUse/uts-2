import java.util.Scanner;//Perintah untuk memasukkan atau memanggil kelas Scanner dari pustaka bawaan Java 

public class main {//Kelas yang bisa diakses dari kelas manapun
    // Indeks yang sama pada semua array merujuk pada film yang sama.
    static final int[] ID_FILM = {1, 2, 3, 4, 5, 6}; // Array untuk menyimpan ID film dengan tipe data integer 
    static final String[] judul = { // Array untuk menyimpan daftar judul film dengan tipe data string
            "Avengers",
            "Spider-Man",
            "Inside Out",
            "Moana",
            "Batman",
            "3726 MDPL"
    };
    static final String[] GENRE = {"Action", "Action", "Animation", "Animation", "Action", "Romantic Drama"};//Array untuk 
    //menyimpan genre film
    static final int[] HARGA = {45000, 40000, 35000, 35000, 45000, 30000}; // Array untuk menyimpan harga film
    static final String[] JADWAL = {"10:00", "13:00", "15:00", "17:00", "19:00", "21:00"}; // Array untuk menyimpan jadwal film
    static final int BARIS = 5; // menentukan jumlah baris kursi ke-5
    static final int KOLOM = 6; // menentukan jumlah baris kursi ke-6
    static final int JUMLAH_KURSI = BARIS * KOLOM; // Jumlah kursi dalam satu penayangan

    static final boolean[][] TERPESAN = new boolean[judul.length][JUMLAH_KURSI];
    // Array 2 dimensi untuk menyimpan status pemesanan kursi setiap film
    // judul.length menentukan jumlah film yang tersedia
    // JUMLAH_KURSI menentukan jumlah kursi untuk setiap film
    // false berarti kursi belum dipesan, sedangkan true berarti kursi sudah dipesan

    // Anggota 4 — Simpan hingga 100 struk selama program berjalan.
    static final String[] RIWAYAT = new String[100];
    static int jumlahTransaksi = 0;



    //TAMI ANGGOTA 1
   public static void main(String[] args) { // Method utama yang menjadi titik awal jalannya program Java.
    Scanner input = new Scanner(System.in); // Perintah untuk menerima input dari pengguna melalui keyboard.
    int menu; // Deklarasi variabel menu dalam tipe data integer.
    do { // Menjalankan perulangan dengan isi dalam {} dijalankan terlebih dahulu, kemudian syarat perulangan diperiksa.
        System.out.println("\n== Bioskop ==="); // \n untuk membuat baris baru sebelum menampilkan tulisan Bioskop.
        System.out.println("1. Lihat daftar film"); // Menampilkan pilihan menu untuk melihat daftar film.
        System.out.println("2. Pesan tiket"); // Menampilkan pilihan menu untuk memesan tiket.
        System.out.println("3. Lihat Riwayat Pemesanan"); // Menampilkan pilihan menu untuk melihat riwayat pemesanan.
        System.out.println("4. Keluar"); // Menampilkan pilihan menu untuk keluar dari program.

        menu = bacaAngka(input, "Pilih menu : ", 1, 4); // Memanggil method bacaAngka untuk menerima dan memvalidasi input pengguna.

        switch (menu) { // Percabangan switch untuk menjalankan fitur sesuai nilai menu yang dipilih pengguna.
            case 1: // Menjalankan perintah jika pengguna memilih menu 1.
                tampilkanDaftarFilm(); // Memanggil method tampilkanDaftarFilm untuk menampilkan daftar film.
                break; // Menghentikan proses pada case 1 agar tidak melanjutkan ke case berikutnya.

            case 2: // Menjalankan perintah jika pengguna memilih menu 2.
                pesanTiket(input); // Memanggil method pesanTiket dan mengirimkan objek Scanner sebagai parameter.
                break; // Menghentikan proses pada case 2 agar tidak melanjutkan ke case berikutnya.

            case 3: // Menjalankan perintah jika pengguna memilih menu 3.
                tampilkanRiwayat(); // Memanggil method tampilkanRiwayat untuk menampilkan riwayat pemesanan.
                break; // Menghentikan proses pada case 3 agar tidak melanjutkan ke case berikutnya.
                }

      } while (menu != 4 && menu != -1);//Perulangan terus berjalan selama menu bukan 4 dan bukan -1. Angka 4 digunakan untuk keluar,
       //sedangkan -1 menandakan input telah berakhir.
    System.out.println("Terima kasih"); // Menampilkan pesan terima kasih setelah perulangan selesai.
    input.close(); // Menutup objek Scanner setelah tidak digunakan lagi.
}

static int bacaAngka(Scanner input, String pesan, int min, int max) {
    // Method untuk membaca input angka sekaligus memeriksa apakah input sesuai dengan ketentuan.
    // Parameter input digunakan untuk membaca masukan, pesan untuk menampilkan instruksi,
    // min untuk batas angka terkecil, dan max untuk batas angka terbesar.

    while (true) { // Melakukan perulangan terus-menerus sampai input valid atau input berakhir.
        System.out.print(pesan); // Menampilkan pesan tanpa berpindah ke baris berikutnya.

        if (!input.hasNextLine()) { // Memeriksa apakah masih ada baris input yang dapat dibaca.
            return -1; // Mengembalikan nilai -1 jika tidak ada input lagi sehingga method selesai.
        }

        String teks = input.nextLine().trim(); // Membaca input pengguna sebagai String dan untuk \n untuk menghapus 
        //spasi di awal serta akhir teks.
        int angka = 0; // Mendeklarasikan variabel angka dengan tipe data integer dan nilai awal 0.
        boolean valid = !teks.isEmpty(); // Menentukan apakah input tidak kosong. Jika kosong, valid bernilai false.

        for (int i = 0; i < teks.length() && valid; i++) {
            // Memeriksa setiap karakter dalam input selama masih ada karakter dan input masih valid.

            int digit = teks.charAt(i) - '0'; // Mengubah karakter angka menjadi nilai integer dengan mengurangi kode karakter '0'.

            if (digit < 0 || digit > 9 || angka > (Integer.MAX_VALUE - digit) / 10) {
                // Memeriksa apakah karakter bukan angka 0-9 atau nilai angka melebihi batas maksimum integer.

                valid = false; // Mengubah status menjadi false jika ditemukan karakter yang tidak valid atau angka terlalu besar.

            } else {
                // Dijalankan jika karakter merupakan angka yang valid dan tidak menyebabkan nilai berlebih.
                angka = angka * 10 + digit; // Menambahkan digit ke variabel angka untuk membentuk bilangan secara bertahap.
            }
        }

        if (valid && angka >= min && angka <= max) {
            // Memeriksa apakah input valid serta berada di antara batas minimum dan maksimum.

            return angka; // Mengembalikan nilai angka ke bagian program yang memanggil method bacaAngka.
        }

        System.out.println("Masukkan angka " + min + " sampai " + max + ".");
        // Menampilkan pesan jika input tidak sesuai dan meminta pengguna memasukkan angka kembali.
    }
}

    // BATAS KERJA ANGGOTA 1 

    static void tampilkanDaftarFilm() {  // Method untuk menampilkan daftar semua film yang tersedia
        for (int film = 0; film < judul.length; film++) { // Perulangan untuk memeriksa setiap film dalam array judul
            tampilkanFilm(film); // Memanggil method tampilkanFilm untuk menampilkan informasi film berdasarkan indeks
        }
    }

    static void tampilkanFilm(int film) {  // Method untuk menampilkan informasi film berdasarkan indeks yang diberikan
        System.out.println(ID_FILM[film] + ". " + judul[film] + " - " + GENRE[film]   // Menampilkan ID, judul, genre, harga tiket, dan jadwal film
                + " - Rp" + HARGA[film] + " - Jadwal: " + JADWAL[film]); // Menampilkan harga tiket film dan jadwal film sesuai indeks
    }
        //anggota 3
    static void tampilkanKursi(int penayangan, boolean[] pilihan) {//menampilkan denah atau dari daftar kursi yang tersedia di bioskop
        System.out.println("O = tersedia, X = terpesan, P = pilihan sementara");//mencetak teks keterangan untuk kursi   
        System.out.println("    1 2 3 4 5 6");//menapilkan angka untuk baris dan kolom untuk kursi
        for (int baris = 0; baris < BARIS; baris++) {//mengulang pencetakan baris kursi satu persatu dari baris atas hingga baris paling bawah
            System.out.print((baris + 1) + "   ");//mencetak nomer baris yang dimulai dari 1 
            for (int kolom = 0; kolom < KOLOM; kolom++) {//mengulang proses pengecekan dan pencetakan setiap kursi dari kiri ke kanan dalam saru baris  
                int kursi = baris * KOLOM + kolom;//mengubah posisi kordinat 2 dimensi menjadi satu nomer urut indeks kursi
                if (TERPESAN[penayangan][kursi]) {//mengecek apakah kursi sudah dalam status terpesan atau belum 
                    System.out.print("X ");//mencetak teks x yang memandakan kursi terebut sudah terpesan
                } else if (pilihan[kursi]) {//mengecek apakah suatu kursi sedang dalam status pilihan sementara oleh user atau 
                    System.out.print("P ");//mencetak teks P yang akan menandakan kursi menjadi pilihan sementara
                } else {//jika satus kursi buka termasuk untuk kedua cabang diatas maka akan masuk pada pengecekan yang terakhir yaitu kursi tersedia
                    System.out.print("O ");//mencetak teks O yang menandakan kursi tersebut tersedai 
                }
            }
            System.out.println();//mencetak jarak 
        }
    }

    static int hitungKursiKosong(int penayangan) {//menghitung jumlah total kursi yang masih kosong atau masih tersedia pada jadwal penayanga trtentu 
        int kosong = 0;//membuat sebuah variabel penampungan perhitungan bertipe bilangan bulat yang memilki nilai awal 0
        for (int kursi = 0; kursi < JUMLAH_KURSI; kursi++) {//mengulang untuk mengecek kursi satu persatu dari kursi yang pertama hingga kursi terakhir 
            if (!TERPESAN[penayangan][kursi]) {//mengecek apakah suatu kursi pada penayangan tertentu belum dipesan 
                kosong++;//menambahkan nilai perhitungan kursi kosong sebesar 1
            }
        }
        return kosong;//mengahkiri jalannya method hitungsisa kosong
    }

    static boolean pilihKursi(Scanner input, int penayangan, int jumlah, boolean[] pilihan) {//menangani proses input pemilihan kursi oleh user  
        //juga sebagai fungsi untuk mengvalidsi untuk apakah kursi yang dipilih valid atau tidak 
        int dipilih = 0;//berfungsi membuat membuat sebuah variabel perhitungan bertipe bilangan bulat yang nila diawalkan diatur dari 0
        while (dipilih < jumlah) {
        //mengulang peroses perhitungan input nomer kursi kepada pengguna secara terus menerus selama jumlah kursi valid yang dipilih belum mencapai total tiket yang ingin dibeli
            tampilkanKursi(penayangan, pilihan);
            //berfungsi untuk memanggil dan menjalankan method tamilkankursi untuk mengecek denah status ketersedian kursisesuai jadwal dan daftar kursi pilihan sementara
            System.out.println("Pilih kursi " + (dipilih + 1) + " dari " + jumlah + ".");
            //menampilkan teks petunjuk kehasil output yang memberi tahu kepada user urutan kursi keberapa yang sedang mereka pilih dari total tiket yang dipesan
            int baris = bacaAngka(input, "Baris: ", 1, BARIS);
            //meminta user untuk memasukan nomer baris kursi sekaligus untuk mengvalidasi agar angka yang dimasukan masih dalam rentang yang valid lalu akan disimpas kedalam variabel
            if (baris == -1) {//mengecek apakah user memilih untuk membatalkan proses pemesanan kursi 
                return false;//menghentikan langsung jalanya method pilihkursi dan juga untuk memberi status false 
            }
            int kolom = bacaAngka(input, "Kolom: ", 1, KOLOM);
            //berfungsi untuk meminta user untuk memasukan nomer kolom kursi sekaligus untuk memastikan angka yang dimasukan sudah valid
            if (kolom == -1) {//mengecek apakah user memilih untuk membatalkan proses pemesanan   
                return false;//menghentikan langsung method pilihankursi dan mengirimkan status false 
            }

            int kursi = (baris - 1) * KOLOM + (kolom - 1);//untuk mengonversi nomer baris dan kolom yang diketik user menjadi nomer urut indeks array
            if (TERPESAN[penayangan][kursi]) {//mengecek apakah kursi pada nomer indeks yang baru saja dihitung tersebut sudah dibeli oleh orang lain sebelumnya 
                System.out.println("Kursi sudah dipesan.");//mencetak teks kursi sudah dipesan 
            } else if (pilihan[kursi]) {
                //mengecek apakah kursi tersebut sudah sempat dipilih sebelumnya oleh user yang sama dalam transaksi pemesanan yang sedang berlaku 
                System.out.println("Kursi sudah dipilih dalam transaksi ini.");//mencetak teks kursi sudah dipilih dalam transaksi ini 
            } else {//menyiapkan pilihan kursi user apabila kursi tersebut dipastikan benar benar kosong
                pilihan[kursi] = true;
                //berfungsi untuk mencatat dan menadai bahwa kursi pada indeks kursi sudah masuk ke dalam daftar pilihan semntara user
                dipilih++;//menambahkan perhitungan jumlah jumlah kursi yang sudah berhasil dipilih sebesar 1
            }
        }
        return true;//mengakhiri fungsi dari pilihankursi juga mengirim status true 
    } 

    // Anggota 4 — Pembayaran, konfirmasi, struk, dan riwayat.
    // Kalikan harga satu tiket dalam rupiah dengan jumlah tiket yang dipilih.
    public static int hitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    // Gunakan Scanner yang sama untuk memesan kursi dan memproses pembayaran.
    // Method ini menyimpan transaksi setelah dikonfirmasi dan tidak mengembalikan nilai.
    static void pesanTiket(Scanner input) {
        if (jumlahTransaksi == RIWAYAT.length) {
            System.out.println("Riwayat penuh. Pemesanan baru tidak dapat disimpan.");
            return;
        }

        tampilkanDaftarFilm();
        int id = bacaAngka(input, "Pilih ID film: ", 1, ID_FILM.length);
        if (id == -1) {
            return;
        }

        // ID mulai dari 1. Karena setiap film punya satu jadwal, indeks film juga indeks penayangan.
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

        // Pilihan disimpan sementara supaya kursi tetap tersedia jika transaksi batal.
        boolean[] pilihan = new boolean[JUMLAH_KURSI];
        if (!pilihKursi(input, penayangan, jumlah, pilihan)) {
            return;
        }

        tampilkanKursi(penayangan, pilihan);
        System.out.println("Film: " + judul[film]);
        System.out.println("Jadwal: " + JADWAL[film]);
        System.out.println("Jumlah tiket: " + jumlah);
        int total = hitungTotal(HARGA[film], jumlah);
        System.out.println("Total harga: Rp" + total);

        String nama;
        do {
            System.out.print("Nama pemesan: ");
            if (!input.hasNextLine()) {
                return;
            }
            nama = input.nextLine().trim();
            if (nama.isEmpty()) {
                System.out.println("Nama pemesan tidak boleh kosong.");
            }
        } while (nama.isEmpty());

        // Gunakan 0 untuk batal. Pembayaran kurang dari total harus diisi ulang.
        int bayar;
        do {
            bayar = bacaAngka(input, "Uang bayar (0 untuk batal): Rp", 0, Integer.MAX_VALUE);
            if (bayar == -1) {
                return;
            }
            if (bayar == 0) {
                System.out.println("Pemesanan dibatalkan.");
                return;
            }
            if (bayar < total) {
                System.out.println("Uang bayar kurang Rp" + (total - bayar) + ".");
            }
        } while (bayar < total);

        System.out.println("Kembalian: Rp" + (bayar - total));
        int konfirmasi = bacaAngka(input, "Konfirmasi (1 = ya, 2 = batal): ", 1, 2);
        if (konfirmasi != 1) {
            System.out.println("Pemesanan dibatalkan.");
            return;
        }

        // Nomor struk dimulai dari 1. Indeks array riwayat dimulai dari 0.
        String struk = buatStruk(jumlahTransaksi + 1, nama, film, pilihan, jumlah, bayar);
        // Setelah konfirmasi, tandai kursi terpesan dan simpan struk ke riwayat.
        for (int kursi = 0; kursi < JUMLAH_KURSI; kursi++) {//
            if (pilihan[kursi]) {//
                TERPESAN[penayangan][kursi] = true;//
            }
        }
        RIWAYAT[jumlahTransaksi] = struk;
        jumlahTransaksi++;

        System.out.println("Pemesanan berhasil.");
        System.out.println(struk);
    }

    // Susun dan kembalikan struk sebagai String dari nomor transaksi, nama, indeks film,
    // array pilihan kursi, jumlah tiket, dan uang bayar dalam rupiah.
    static String buatStruk(int id, String nama, int film, boolean[] pilihan, int jumlah, int bayar) {
        String daftarKursi = "";
        for (int kursi = 0; kursi < pilihan.length; kursi++) {
            if (pilihan[kursi]) {
                if (!daftarKursi.isEmpty()) {
                    daftarKursi += ", ";
                }
                // Bagikan indeks dengan jumlah kolom untuk baris, lalu pakai sisanya untuk kolom.
                int baris = kursi / KOLOM + 1;
                int kolom = kursi % KOLOM + 1;
                daftarKursi += baris + "-" + kolom;
            }
        }

        int total = hitungTotal(HARGA[film], jumlah);
        return "=== Struk Pemesanan #" + id + " ==="
                + "\nNama: " + nama
                + "\nFilm: " + judul[film]
                + "\nJadwal: " + JADWAL[film]
                + "\nKursi (baris-kolom): " + daftarKursi
                + "\nJumlah tiket: " + jumlah
                + "\nTotal harga: Rp" + total
                + "\nUang bayar: Rp" + bayar
                + "\nKembalian: Rp" + (bayar - total);
    }

    // Tampilkan semua struk yang tersimpan dengan for, tanpa parameter atau nilai balik.
    static void tampilkanRiwayat() {
        System.out.println("\n=== Riwayat Pemesanan ===");
        if (jumlahTransaksi == 0) {
            System.out.println("Belum ada pemesanan.");
            return;
        }

        // Baca hanya bagian array yang sudah terisi.
        for (int transaksi = 0; transaksi < jumlahTransaksi; transaksi++) {
            System.out.println(RIWAYAT[transaksi]);
            System.out.println();
        }
    }
}
