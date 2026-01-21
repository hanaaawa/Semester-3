package Pertemuan_9;

public class Soal2 {
    static class BangunDatar {
        public double luas() {
            return 0;
        }
    }

    static class Persegi extends BangunDatar {
        double sisi;

        public Persegi(double sisi) {
            this.sisi = sisi;
        }

        @Override
        public double luas() {
            return sisi * sisi;
        }
    }

    static class Lingkaran extends BangunDatar {
        double sisi; 

        public Lingkaran(double sisi) {
            this.sisi = sisi;
        }

        @Override
        public double luas() {
            return Math.PI * sisi * sisi;
        }
    }

    static class Segitiga extends BangunDatar {
        double sisi;

        public Segitiga(double sisi) {
            this.sisi = sisi;
        }

        @Override
        public double luas() {
            return (Math.sqrt(3) / 4) * sisi * sisi;
        }
    }

    public static void main(String[] args) {
        Persegi persegi = new Persegi(4);
        Lingkaran lingkaran = new Lingkaran(3);
        Segitiga segitiga = new Segitiga(5);

        System.out.println("Luas Persegi: " + persegi.luas());
        System.out.println("Luas Lingkaran: " + lingkaran.luas());
        System.out.println("Luas Segitiga: " + segitiga.luas());
    }
}