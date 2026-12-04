import java.util.Scanner;/*Perintah untuk memasukkan atau memanggil kelas Scanner dari pustaka bawaan Java 
 */

public class main {//Kelas yang bisa diakses dari kelas manapun

    public static void main(String[] args){//Method utama yang menjadi titik awal jalannya program java
        Scanner input = new Scanner(System.in);//Perintah untuk menerima input dari pengguna melalui keyboard 
        int menu;//Deklarasi variabel menu dalam tipe data integer
        do {// Menjalankan perulangan dengan isi dalam {} di jalankan terlebih dahulu baru syarat perulangannya di cek  
             System.out.println("\n== Bioskop ===");// \n sebagai tap kemudian menampilkan tulisan Bioskop diikuti baris baru
             System.out.println("1. Lihat daftar film");//Menampilkan pesan 1. Lihat daftar film kemudian pindah baris 
             System.out.println("2. Pesan tiket");//Menampilkan pesan 2. Pesan tiket kemudian pindah baris 
             System.out.println("3. Lihat Riwayat Pemesanan");//Menampilkan pesan 3. Lihat Riwayat Pemesanan kemudian pindah baris 
             System.out.println("4. Keluar");//Menampilkan pesan 4. Keluar kemudian pindah baris 
             menu = bacaAngka(input, "Pilih menu : ",1,4);
        }while(menu != 4 && menu != -1);// Perulangan while jika keadaan menu != 4 && menu != -1
            System.out.println("Terima kasih");//Menampilkan pesan 1. Lihat daftar film kemudian pindah baris 
            input.close();//Berfungsi untuk menutup program ketika fitur ini pertama telah selesai dijalankan 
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

