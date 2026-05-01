/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package stbhinneka.orangutan; 

/**
 *
 * @author Kelompok 6
 */
abstract class Orangutan {
    private String nama;
    private final String jenisKelamin;
    private final String ciriKhasRambut;
    private int usia;

    public Orangutan(String nama, String jenisKelamin, String ciriKhasRambut, int usia) {
        setNama(nama);
        this.jenisKelamin = jenisKelamin;
        this.ciriKhasRambut = ciriKhasRambut;
        setUsia(usia);
    }

    public String getNama() { return nama; }

    private void setNama(String nama) {
        if (nama == null || nama.isEmpty()) {
            System.out.println("Nama tidak boleh kosong");
        } else {
            this.nama = nama;
        }
    }

    public String getJenisKelamin() { return jenisKelamin; }
    public String getCiriKhasRambut() { return ciriKhasRambut; }
    public int getUsia() { return usia; }

    private void setUsia(int usia) {
        if (usia < 0) {
            System.out.println("Data usia tidak valid");
            this.usia = 0;
        } else {
            this.usia = usia; 
        }
    }

    abstract void tampilkanInfo(); 
} 



class SumatraOrangutan extends Orangutan { 

    public SumatraOrangutan(String nama, String jk, String rambut, int usia) {
        super(nama, jk, rambut, usia);
    }

    @Override
    void tampilkanInfo() {
        System.out.println("=== OrangUtan Sumatra ===");
        System.out.println("Nama        : " + getNama());
        System.out.println("Jenis Kelamin: " + getJenisKelamin());
        System.out.println("Ciri Rambut : " + getCiriKhasRambut());
        System.out.println("Usia        : " + getUsia());
        System.out.println("Populasi    : ±13.000");
    }

    void identifikasi(String warnaRambut) {
        System.out.println("Warna rambut: " + warnaRambut);
    }

    void identifikasi(String warnaRambut, String bentukWajah) {
        System.out.println("Warna rambut: " + warnaRambut + ", Bentuk wajah: " + bentukWajah);
    }
}



public class Main {
    public static void main(String[] args) {

        Orangutan[] daftarHaven = new Orangutan[6];
        daftarHaven[0] = new SumatraOrangutan("Krismon",  "Jantan", "Merah Jahe", 29);
        daftarHaven[1] = new SumatraOrangutan("Leuser",   "Jantan", "Merah Jahe", 26);
        daftarHaven[2] = new SumatraOrangutan("Fahzren",  "Jantan", "Merah Jahe", 27);
        daftarHaven[3] = new SumatraOrangutan("Dina",     "Betina", "Merah Jahe", 11);
        daftarHaven[4] = new SumatraOrangutan("Lewis",    "Jantan", "Merah Jahe", 24);
        daftarHaven[5] = new SumatraOrangutan("Dek NONG", "Betina", "Merah Jahe", 27);

        for (Orangutan o : daftarHaven) {
            o.tampilkanInfo();
            System.out.println();
        }

        SumatraOrangutan s = new SumatraOrangutan("Contoh", "Jantan", "Merah Jahe", 29);
        s.identifikasi("Merah Jahe");
        s.identifikasi("Merah Jahe", "Bulat (cheekpads)");
    }
}