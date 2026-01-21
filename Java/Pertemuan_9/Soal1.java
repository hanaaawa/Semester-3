package Pertemuan_9;

public class Soal1 {
    static class Hewan {
        String nama;
        int usia;

        public Hewan(String nama, int usia) {
            this.nama = nama;
            this.usia = usia;
        }
    }

    static class Kucing extends Hewan {
        public Kucing(String nama, int usia) {
            super(nama, usia);
        }

        public void bersuara() {
            System.out.println("Meong....... Meong...... Meong.......");
        }
    }
  
    public static void main(String[] args) {
        Kucing kucing = new Kucing("handul", 2);
        System.out.println("Nama : " + kucing.nama);
        System.out.println("Usia : " + kucing.usia);
        kucing.bersuara();
    }
}
