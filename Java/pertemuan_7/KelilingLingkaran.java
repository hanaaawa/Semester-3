package pertemuan_7;

import java.util.Scanner;

public class KelilingLingkaran {

    // Konstruktor
    public KelilingLingkaran(double r) {
        double keliling = 2 * Math.PI * r;
        System.out.println("Keliling lingkaran dengan jari-jari " + r + " adalah " + keliling);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jari-jari lingkaran: ");
        double jari = input.nextDouble();

        // Panggil konstruktor (langsung hitung dan tampilkan)
        new KelilingLingkaran(jari);

        input.close();
    }
}
