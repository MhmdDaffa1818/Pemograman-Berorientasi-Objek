package soal3;

public class Main {
    public static void main(String[] args) {
        StudentWorker sw = new StudentWorker("Daffa", 20, "2023001", 3_000_000);

        sw.tampilkanInfo();
        sw.belajar();
        sw.bekerja();

        System.out.println("------------------------------");

        // Objek yang sama bisa dipandang sebagai tiga tipe berbeda
        Person p = sw;
        Student s = sw;
        Worker w = sw;
        System.out.println("Sebagai Person  : " + p.getNama());
        System.out.println("Sebagai Student : NIM " + s.getNim());
        System.out.printf("Sebagai Worker  : Gaji Rp%,.0f%n", w.getGaji());
    }
}