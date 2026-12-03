package soal3;

/** Super class: data umum seorang manusia. */
public class Person {
    private String nama;
    private int umur;

    public Person(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public String getNama() { return nama; }
    public int getUmur() { return umur; }

    public void tampilkanInfo() {
        System.out.println("Nama      : " + nama);
        System.out.println("Umur      : " + umur + " tahun");
    }
}