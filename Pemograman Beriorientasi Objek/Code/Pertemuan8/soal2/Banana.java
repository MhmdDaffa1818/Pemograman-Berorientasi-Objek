package soal2;

/** Sub class 2: turunan Fruits. */
public class Banana extends Fruits {
    private int jumlahSisir;

    public Banana(String nama, String warna, double harga, int jumlahSisir) {
        super(nama, warna, harga);
        this.jumlahSisir = jumlahSisir;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Sisir     : " + jumlahSisir);
        System.out.println("Rasa      : Manis dan lembut");
    }
}