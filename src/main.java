import java.util.Scanner;

public class main {

    public static void main(String[] args){
        System.err.println("Test");
        System.out.println("haiiiiiiiii");
        System.out.println("APALAH");
        
    }
    public static void printMessage(){
        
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
    public static void main(String[] args) {// Metode main untuk mencoba program
        
        Scanner input = new Scanner(System.in);// Membuat Scanner untuk menerima input pengguna

        String[] judulFilm = {// Array untuk menyimpan daftar judul film
            "Avengers",
            "Spider-Man",
            "Inside Out",
            "Moana",
            "Batman"
        };
        
        int[] hargaFilm = {// Array untuk menyimpan harga setiap film
            45000, 40000, 35000, 35000, 45000
        };
        pesanTiket(input, judulFilm, hargaFilm);// Memanggil
    }
}
