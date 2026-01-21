package pertemuan_4;
import java.util.Scanner;

public class Quiz3 {

    // Fungsi rekursif untuk menghitung jumlah deret 1 sampai n
    public static int jumlahDeret(int n) {
        if (n == 1) { // basis rekursi
            System.out.print("1");
            return 1;
        } else {
            System.out.print(n + " + ");
            return n + jumlahDeret(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai n: ");
        int n = input.nextInt();
        int hasil = jumlahDeret(n);
        System.out.println(" Jumlah Deret " + n + " adalah: " + hasil);
    }
}