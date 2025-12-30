package penumpang;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama        : ");
        String nama = input.nextLine();

        System.out.print("Masukkan No Tiket    : ");
        String noTiket = input.nextLine();

        System.out.print("Jenis Penumpang (1.Reguler / 2.VIP): ");
        int pilihan = input.nextInt();

        Penumpang p;
        
        System.out.println("\n===DATA PENUMPANG===");

        if (pilihan == 1) {
            p = new PenumpangReguler(nama, noTiket);
            p.tampilkanData("Reguler");
        } else {
            p = new PenumpangVIP(nama, noTiket);
            p.tampilkanData("VIP");
        }
    }
}
