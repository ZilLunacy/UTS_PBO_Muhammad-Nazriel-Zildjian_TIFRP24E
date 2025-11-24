package klinik;

import java.util.ArrayList;
import java.util.Scanner;

public class UTS {

    static Scanner input = new Scanner(System.in);
    static ArrayList<TenagaMedis> dataMedis = new ArrayList<>();
    static ArrayList<Pasien> dataPasien = new ArrayList<>();


    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println("\n=== MENU KLINIK ===");
            System.out.println("1. Tambah Tenaga Medis");
            System.out.println("2. Tampilkan Semua Tenaga Medis");
            System.out.println("3. Cari Tenaga Medis");
            System.out.println("4. Ubah Data Tenaga Medis");
            System.out.println("5. Cek Status Tenaga Medis");
            System.out.println("6. Tambah Pasien");
            System.out.println("7. Tampilkan Pasien");
            System.out.println("8. Dokter Periksa Pasien");

            System.out.println("9. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1 -> tambahData();
                case 2 -> tampilkanData();
                case 3 -> cariData();
                case 4 -> ubahData();
                case 5 -> cekStatus();
                case 6 -> tambahPasien();
                case 7 -> tampilkanPasien();
                case 8 -> dokterPeriksaPasien();
                case 9 -> System.out.println("Program selesai.");
                default -> System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 9);
    }

    // ===============================
    // 1. Tambah Data Tenaga Medis
    // ===============================
    public static void tambahData() {
        System.out.println("1. Dokter");
        System.out.println("2. Perawat");
        System.out.print("Pilih jenis tenaga medis: ");
        int pilih = input.nextInt();
        input.nextLine();

        System.out.print("ID: ");
        String id = input.nextLine();

        System.out.print("Nama: ");
        String nama = input.nextLine();

        System.out.print("Usia: ");
        int usia = input.nextInt();
        input.nextLine();

        if (pilih == 1) {
            System.out.print("Spesialis: ");
            String spe = input.nextLine();
            dataMedis.add(new Dokter(id, nama, usia, spe));
        } else if (pilih == 2) {
            System.out.print("Shift: ");
            String shift = input.nextLine();
            System.out.print("Ruangan: ");
            String ruang = input.nextLine();
            dataMedis.add(new Perawat(id, nama, usia, shift, ruang));
        }

        System.out.println("Data berhasil ditambahkan!");
    }

    // ===============================
    // 2. Tampilkan Semua Data
    // ===============================
    public static void tampilkanData() {
        if (dataMedis.isEmpty()) {
            System.out.println("Belum ada data.");
            return;
        }

        for (TenagaMedis t : dataMedis) {
            System.out.println("----------------------");
            t.tampilkanInfo();
        }
    }

    // ===============================
    // 3. Cari Data
    // ===============================
    public static void cariData() {
        System.out.print("Masukkan ID yang dicari: ");
        String id = input.nextLine();

        for (TenagaMedis t : dataMedis) {
            if (t.getId().equals(id)) {
                System.out.println("Data ditemukan:");
                t.tampilkanInfo();
                return;
            }
        }

        System.out.println("Data tidak ditemukan.");
    }

    // ===============================
    // 4. Ubah Data
    // ===============================
    public static void ubahData() {
        System.out.print("Masukkan ID tenaga medis: ");
        String id = input.nextLine();

        for (TenagaMedis t : dataMedis) {
            if (t.getId().equals(id)) {
                System.out.print("Nama baru: ");
                t.setNama(input.nextLine());

                System.out.print("Usia baru: ");
                t.setUsia(input.nextInt());
                input.nextLine();

                System.out.println("Data berhasil diubah!");
                return;
            }
        }

        System.out.println("Data tidak ditemukan.");
    }

    // ===============================
    // 5. Cek Status
    // ===============================
    public static void cekStatus() {
        System.out.print("Masukkan ID tenaga medis: ");
        String id = input.nextLine();

        for (TenagaMedis t : dataMedis) {
            if (t.getId().equals(id)) {
                t.cekStatus();
                return;
            }
        }

        System.out.println("Data tidak ditemukan.");
    }
    // ===============================
    // 6. Pasien
    // ===============================  
    public static void tambahPasien() {
        System.out.print("ID Pasien: ");
        String id = input.nextLine();
        System.out.print("Nama Pasien: ");
        String nama = input.nextLine();
        System.out.print("Keluhan: ");
        String keluhan = input.nextLine();

        dataPasien.add(new Pasien(id, nama, keluhan));
        System.out.println("Data pasien ditambahkan!");
        
        return;
        
    }
    
    public static void tampilkanPasien() {
        if (dataPasien.isEmpty()) {
            System.out.println("Belum ada data pasien!");
            return;
        }

        for (Pasien p : dataPasien) {
            System.out.println("--------------------");
            p.tampilkanData();
        }

        return;
    }

    
    public static void dokterPeriksaPasien() {

        boolean adaDokter = false;
        for (TenagaMedis t : dataMedis) {
            if (t instanceof Dokter) {
                adaDokter = true;
                break;
            }
        }

        if (!adaDokter) {
            System.out.println("Belum ada dokter yang terdaftar!");
            return;
        }

        if (dataPasien.isEmpty()) {
            System.out.println("Belum ada pasien!");
            return;
        }

        System.out.print("ID Dokter: ");
        String idDok = input.nextLine();

        Dokter d = null;
        for (TenagaMedis t : dataMedis) {
            if (t instanceof Dokter && t.getId().equals(idDok)) {
                d = (Dokter) t;
                break;
            }
        }

        if (d == null) {
            System.out.println("Dokter tidak ditemukan!");
            return;
        }

        System.out.print("ID Pasien: ");
        String idP = input.nextLine();

        Pasien p = null;
        for (Pasien px : dataPasien) {
            if (px.getIdPasien().equals(idP)) {
                p = px;
                break;
            }
        }

        if (p == null) {
            System.out.println("Pasien tidak ditemukan!");
            return;
        }

        d.periksaPasien(p);
        return;
    }
}
