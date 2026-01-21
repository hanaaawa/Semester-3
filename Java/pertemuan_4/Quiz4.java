package pertemuan_4;
import java.util.Scanner;

public class Quiz4 {
    public static int pertambahan(int a, int b){
        return a + b;
    }
    public static int perkurangan(int a, int b){
        return a - b;
    }
     public static int perkalian(int a, int b){
        return a * b;
     }
      public static int pembagian(int a, int b){
        return a / b;
      }
    static void operasi(int a, int b, int pilihan) {
        switch (pilihan) {
            case 1:
                System.out.println("hasil penjumlahan: " + pertambahan(a, b));
                break;
            case 2:
                System.out.println("hasil penjumlahan: " + perkurangan(a, b));
                break;
            case 3:
                System.out.println("hasil penjumlahan: " + perkalian(a, b));
                break;
            case 4:
                if (b != 0) {
                    System.out.println("hasil penjumlahan: " + pembagian(a, b));
                } else {
                    System.out.println("Angka kedua tidak bisa nol!");
                }
                break;
            default:
                System.out.println("Pilihan tidak valid!");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int a = input.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int b = input.nextInt();

        System.out.println("Pilih operasi:");
        System.out.println("1. Tambah (+)");
        System.out.println("2. Kurang (-)");
        System.out.println("3. Kali (*)");
        System.out.println("4. Bagi (/)");

        System.out.print("Masukkan pilihan (1-4): ");
        int pilihan = input.nextInt();

        operasi(a, b, pilihan);
    }
}