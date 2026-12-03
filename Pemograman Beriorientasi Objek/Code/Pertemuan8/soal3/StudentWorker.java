package soal3;

public class StudentWorker extends Person implements Student, Worker {
    private String nim;
    private double gaji;

    public StudentWorker(String nama, int umur, String nim, double gaji) {
        super(nama, umur);
        this.nim = nim;
        this.gaji = gaji;
    }

    @Override
    public String getNim() { return nim; }

    @Override
    public double getGaji() { return gaji; }

    @Override
    public void belajar() {
        System.out.println(getNama() + " sedang belajar untuk ujian.");
    }

    @Override
    public void bekerja() {
        System.out.println(getNama() + " sedang bekerja paruh waktu.");
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("NIM       : " + nim);
        System.out.printf("Gaji      : Rp%,.0f%n", gaji);
    }
}