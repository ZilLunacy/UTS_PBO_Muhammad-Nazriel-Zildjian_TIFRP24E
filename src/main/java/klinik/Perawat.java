package klinik;

// Subclass (Inheritance)
public class Perawat extends TenagaMedis {

    private String shift;
    private String ruangan;

    // Constructor berparameter
    public Perawat(String id, String nama, int usia, String shift, String ruangan) {
        super(id, nama, usia);
        this.shift = shift;
        this.ruangan = ruangan;
    }

    public String getShift() { return shift; }
    public void setShift(String shift) { this.shift = shift; }

    public String getRuangan() { return ruangan; }
    public void setRuangan(String ruangan) { this.ruangan = ruangan; }

    // Method tambahan
    public void bantuPemeriksaan() {
        System.out.println(getNama() + " sedang membantu pemeriksaan pasien.");
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Shift: " + shift);
        System.out.println("Ruangan: " + ruangan);
    }
}
