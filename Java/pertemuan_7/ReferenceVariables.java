package pertemuan_7;

public class ReferenceVariables {

    public static void ubahJari(double[] jari) {
        jari[0] = jari[0] * 2; // ubah nilai lewat referensi
    }

    public static void main(String[] args) {
        double[] jari = {7.0};

        System.out.println("Sebelum diubah: jari-jari = " + jari[0]);
        ubahJari(jari);
        System.out.println("Setelah diubah: jari-jari = " + jari[0]);
    }
}
