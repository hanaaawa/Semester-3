package pertemuan_7;

import java.util.Scanner;

public class TypicalCalling {
    public TypicalCalling(double r) {
        double keliling = 2 * Math.PI * r;
        System.out.println("Keliling lingkaran dengan jari-jari " + r + " adalah " + keliling);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jari-jari: ");
        double r = input.nextDouble();

        // Memanggil konstruktor (sebagai contoh calling sequence)
        new TypicalCalling(r);

        input.close();
    }
}