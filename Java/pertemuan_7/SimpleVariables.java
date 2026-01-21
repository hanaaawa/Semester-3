package pertemuan_7;

import java.util.Scanner;

public class SimpleVariables {

    public static double hitungKeliling(double r) {
        double temp; 
        temp = 2 * Math.PI * r;
        return temp;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jari-jari: ");
        double r = input.nextDouble();

        double hasil = hitungKeliling(r);
        System.out.println("Keliling lingkaran dengan jari-jari " + r + " adalah " + hasil);

        input.close();
    }
}
