public class Soal2 {
    public static void main(String[] args) {

        // 1. Pembagian dengan nol
        try {
            int hasil = 15 / 0;
            System.out.println(hasil);
        } catch (Exception e) {
            System.out.println("1. " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }

        // 2. Memanggil method pada objek null
        try {
            String nama = null;
            System.out.println(nama.length());
        } catch (Exception e) {
            System.out.println("2. " + e.getClass().getSimpleName());
        }

        // 3. Parsing string non-angka
        try {
            int nilai = Integer.parseInt("sepuluh");
            System.out.println(nilai);
        } catch (Exception e) {
            System.out.println("3. " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }

        // 4. Indeks array di luar batas
        try {
            int[] data = {1, 2};
            System.out.println(data[5]);
        } catch (Exception e) {
            System.out.println("4. " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }
    }
}