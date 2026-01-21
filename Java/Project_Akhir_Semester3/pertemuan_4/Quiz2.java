package pertemuan_4;
import java.util.Scanner;
public class Quiz2 {
    public static double hitung(int a, int b, char operator) {
        switch (operator) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return b != 0 ? (double)a / b : 0;
            default: 
                System.out.println("Operator tidak valid!");
                return 0;
        }
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka pertama: ");
        int x = input.nextInt();
        System.out.print("Masukkan angka kedua: ");
        int y = input.nextInt();
        System.out.print("Masukkan operator (+, -, *, /): ");
        char op = input.next().charAt(0);

        double hasil = hitung(x, y, op);
        System.out.println("Hasil: " + hasil);
        input.close();
    }
}