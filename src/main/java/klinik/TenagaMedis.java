package klinik;

// Superclass
public class TenagaMedis {
    // Private atribut (Encapsulation)
    private String id;
    private String nama;
    private int usia;

    // Constructor berparameter
    public TenagaMedis(String id, String nama, int usia) {
        this.id = id;
        this.nama = nama;
        this.usia = usia;
    }

    // Getter & Setter
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public int getUsia() { return usia; }
    public void setUsia(int usia) { this.usia = usia; }

    // Method tambahan
    public void tampilkanInfo() {
        System.out.println("ID: " + id);
        System.out.println("Nama: " + nama);
        System.out.println("Usia: " + usia);
    }

    public void cekStatus() {
        System.out.println(nama + " sedang bertugas di klinik.");
    }
}

