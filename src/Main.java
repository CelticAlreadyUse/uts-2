import java.util.Scanner;

public class Main {
   static final int[] ID_FLIM = {1, 2, 3, 4, 5};// Array untuk menyimpan ID film
   static final String[] judul = {// Array untuk menyimpan daftar judul film
            "Avengers",
            "Spider-Man",
            "Inside Out",
            "Moana",
            "Batman", 
            "3726 MDPL "
    };
    static final String[] GENRE = {"Action", "Action", "Animation", "Animation", "Action", "Horror"};// Array untuk menyimpan genre film
    static final int[] HARGA = {45000, 40000, 35000, 35000, 45000, 30000};// Array untuk menyimpan harga film
    static final String[] JADWAL = {"10:00", "13:00", "15:00", "17:00", "19:00", "21:00"};// Array untuk menyimpan jadwal film
    static final int JUMLAH_JADWAL = 2;// Konstanta untuk menyimpan jumlah jadwal yang tersedia

    public static int cariFilm(String[] judulFilm, String filmDicari) {// Fungsi untuk mencari film menggunakan Linear Search
        for (int i = 0; i < judulFilm.length; i++) {// Perulangan untuk memeriksa setiap judul film
            
        if (judulFilm[i].equalsIgnoreCase(filmDicari)) {// Membandingkan judul film dengan film yang dicari
                
        return i;// Mengembalikan indeks film jika ditemukan
            }
        }
        return -1;// Mengembalikan -1 jika film tidak ditemukan
    }

    public static int hitungTotal(int harga, int jumlah) {// Fungsi untuk menghitung total harga tiket
        
        int total = harga * jumlah;// Mengalikan harga tiket dengan jumlah tiket
        
        return total;// Mengembalikan hasil perhitungan
    }

    public static void pesanTiket(Scanner input,String[] judulFilm, int[] hargaFilm) {// Prosedur untuk melakukan pemesanan tiket


        System.out.print("Pilih film: ");// Meminta pengguna memasukkan judul film
        String film = input.nextLine();// Menyimpan judul film yang dimasukkan oleh pengguna

        int indeks = cariFilm(judulFilm, film);// Memanggil fungsi cariFilm untuk mencari film

        if (indeks >= 0) {  // Memeriksa apakah film ditemukan
            
            System.out.print("Jumlah tiket: ");// Meminta pengguna memasukkan jumlah tiket
            int jumlah = input.nextInt();// menyimpan jumlah flm yang ingin di masukan oleh pengguna 

            input.nextLine();// Membersihkan karakter enter setelah input angka

            if (jumlah > 0) {// Memeriksa apakah jumlah tiket lebih dari 0
                
                int total = hitungTotal(hargaFilm[indeks], jumlah);// Menghitung total harga tiket

                System.out.println("Film: " + judulFilm[indeks]);// menampilkan 
                System.out.println("Jumlah tiket: " + jumlah);// menampilkan
                System.out.println("Total harga: Rp" + total);// menampilkan 

            } else {

                System.out.println("Jumlah tiket tidak valid.");  // Menampilkan pesan jika jumlah tiket tidak valid
            }

        } else {

            System.out.println("Film tidak ditemukan.");// Menampilkan pesan jika film tidak ditemukan
        }
    }

    static void tampilkanFilm(int film) {//menampilkan informasi film berdasarkan indeks yang diberikan
        System.out.println(ID_FLIM[film] + ". " + judul[film] + " - " + GENRE[film] + //menampilkan ID film, judul, genre, harga, dan jadwal film
        " - Rp" + HARGA[film] + " - Jadwal: " + JADWAL[film]);//total harga dan jadwal film
        System.out.print("   Jadwal");//menampilkan jadwal film
        for (int jadwal = 0; jadwal < JUMLAH_JADWAL; jadwal++) {//perulangan untuk menampilkan jadwal film
            System.out.print(" " + JADWAL[jadwal]);//menampilkan jadwal film
        }
        System.out.println();//menampilkan baris baru setelah menampilkan jadwal film
    }

    public static void main(String[] args) {// Metode main untuk mencoba program
        Scanner input = new Scanner(System.in);// Membuat Scanner untuk menerima input pengguna
        
        int[] hargaFilm = {// Array untuk menyimpan harga setiap film
            45000, 40000, 35000, 35000, 45000
        };
        pesanTiket(input, judul, hargaFilm);// Memanggil prosedur pemesanan tiket
    
    }
}

    
    
    
