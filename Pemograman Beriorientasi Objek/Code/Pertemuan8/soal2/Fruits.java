package soal2;

/** Super class: data umum semua buah. */
public class Fruits {
    private String nama;
    private String warna;
    private double harga; // per kg

    public Fruits(String nama, String warna, double harga) {
        this.nama = nama;
        this.warna = warna;
        this.harga = harga;
    }

    public String getNama() { return nama; }
    public String getWarna() { return warna; }
    public double getHarga() { return harga; }

    public void tampilkanInfo() {
        System.out.println("Nama Buah : " + nama);
        System.out.println("Warna     : " + warna);
        System.out.printf("Harga     : Rp%,.0f/kg%n", harga);
    }
}