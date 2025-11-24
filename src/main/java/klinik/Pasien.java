package klinik;

public class Pasien {
    private String idPasien;
    private String namaPasien;
    private String keluhan;

    // Constructor
    public Pasien(String idPasien, String namaPasien, String keluhan) {
        this.idPasien = idPasien;
        this.namaPasien = namaPasien;
        this.keluhan = keluhan;
    }

    // Getter & Setter
    public String getIdPasien() { return idPasien; }
    public String getNamaPasien() { return namaPasien; }
    public String getKeluhan() { return keluhan; }

    public void setKeluhan(String keluhan) { this.keluhan = keluhan; }

    // Method tambahan
    public void tampilkanData() {
        System.out.println("ID Pasien: " + idPasien);
        System.out.println("Nama Pasien: " + namaPasien);
        System.out.println("Keluhan: " + keluhan);
    }
}
