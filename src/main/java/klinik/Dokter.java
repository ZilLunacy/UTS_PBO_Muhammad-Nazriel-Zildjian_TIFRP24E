package klinik;

// Subclass (Inheritance)
public class Dokter extends TenagaMedis {

    private String spesialis;
    private int jumlahPasien;

    // Constructor berparameter
    public Dokter(String id, String nama, int usia, String spesialis) {
        super(id, nama, usia);
        this.spesialis = spesialis;
        this.jumlahPasien = 0;
    }

    public String getSpesialis() { return spesialis; }
    public void setSpesialis(String spesialis) { this.spesialis = spesialis; }

    public int getJumlahPasien() { return jumlahPasien; }

    // Association: Dokter memeriksa pasien
    public void periksaPasien(Pasien p) {
        jumlahPasien++;
        System.out.println(getNama() + " sedang memeriksa pasien " + p.getNamaPasien());
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Spesialis: " + spesialis);
        System.out.println("Total pasien yang diperiksa: " + jumlahPasien);
    }
}

