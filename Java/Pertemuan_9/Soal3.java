package Pertemuan_9;
class Pegawai {
    String nama;
    double gajiPokok;

    public double hitungGaji() {
        return gajiPokok;
    }
}

class PegawaiTetap extends Pegawai {
    double tunjangan;

    @Override
    public double hitungGaji() {
        return gajiPokok + tunjangan;
    }
}

class PegawaiKontrak extends Pegawai {
    double bonusPerProyek;
    int jumlahProyek;

    @Override
    public double hitungGaji() {
        return gajiPokok + (bonusPerProyek * jumlahProyek);
    }
}

public class Soal3 {
    public static void main(String[] args) {

        PegawaiTetap pt = new PegawaiTetap();
        pt.nama = "Adellit";
        pt.gajiPokok = 8000000;
        pt.tunjangan = 2000000;

        PegawaiKontrak pk = new PegawaiKontrak();
        pk.nama = "Hana";
        pk.gajiPokok = 4000000;
        pk.bonusPerProyek = 1000000;
        pk.jumlahProyek = 5;

        System.out.printf("Nama Pegawai Tetap   : %s\n", pt.nama);
        System.out.printf("Gaji Pegawai Tetap   : %.0f\n\n", pt.hitungGaji());

        System.out.printf("Nama Pegawai Kontrak : %s\n", pk.nama);
        System.out.printf("Gaji Pegawai Kontrak : %.0f\n", pk.hitungGaji());
    }
}