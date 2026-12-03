package soal2;

public class Main {
    public static void main(String[] args) {
        Fruits buah = new Fruits("Buah Umum", "Beragam", 10_000);
        Apple apel = new Apple("Apel", "Merah", 35_000, "Fuji");
        Banana pisang = new Banana("Pisang", "Kuning", 20_000, 3);

        // Polimorfisme: subclass dipanggil lewat tipe Fruits
        Fruits[] semua = { buah, apel, pisang };
        for (Fruits f : semua) {
            f.tampilkanInfo();
            System.out.println("------------------------------");
        }
    }
}