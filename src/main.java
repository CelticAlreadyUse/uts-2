import java.util.Scanner;

public class main {

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int menu;
        do {
             System.out.println("\n== Bioskop ===");
             System.out.println("1. Lihat daftar film");
             System.out.println("2. Pesan tiket");
             System.out.println("3. Lihat Riwayat Pemesanan");
             System.out.println("4. Keluar");

        }while(menu != 4 && menu != -1){
            System.out.println("Terima kasih");
            input.close();
        }

    }
}
