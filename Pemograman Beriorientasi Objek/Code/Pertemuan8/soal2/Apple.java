package soal2;

/** Sub class 1: turunan Fruits. */
public class Apple extends Fruits {
    private String varietas;

    public Apple(String nama, String warna, double harga, String varietas) {
        super(nama, warna, harga);
        this.varietas = varietas;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Varietas  : " + varietas);
        System.out.println("Rasa      : Manis dan renyah");
    }
}