package soal1;
class Employee {
    String nama;
    String jabatan;
    double gaji;

    Employee(String nama,String jabatan, double gaji) {
        this.nama = nama;
        this.jabatan = jabatan;
        this.gaji = gaji;
        
    }

    void tampilkanData() {
        System.out.println("Nama Karyawan: " + nama);
        System.out.println("Gaji: Rp" + gaji);
    }
}