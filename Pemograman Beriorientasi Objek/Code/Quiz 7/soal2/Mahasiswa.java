public class Mahasiswa {
    private String nim;
    private String nama;
    private double NilaiUTS;
    private double NilaiUAS;
    private double NilaiTugas;

    public Mahasiswa(String nim, String nama, double NilaiUTS, double NilaiUAS, double NilaiTugas){
        this.nim = nim;
        this.nama = nama;
        setNilaiUTS(NilaiUTS);
        setNilaiUAS(NilaiUAS);
        setNilaiTugas(NilaiTugas);
    }

    private boolean validNilai(double nilai){
        return nilai >= 0 && nilai <= 100;
    }
    public String getNim(){
        return nim;
    }
    public String getNama(){
        return nama;
    }
    public double getNilaiTugas(){
        return NilaiTugas;
    }
    public void setNilaiTugas(double NilaiTugas){
        if(validNilai(NilaiTugas)){
            this.NilaiTugas = NilaiTugas;
        }else{
            System.out.println("Perubahan ditolak! nilai harus diantara 0-100");
        }
    }
    public double getNilaiUTS(){
        return NilaiUTS;
    }
    public void setNilaiUTS(double NilaiUTS){
        if(validNilai(NilaiUTS)){
            this.NilaiUTS = NilaiUTS;
        }else{
            System.out.println("Perubahan ditolak! nilai harus diantara 0-100");
        }
    }
    public double getNilaiUAS(){
        return NilaiUAS;
    }
    public void setNilaiUAS(double NilaiUAS){
        if(validNilai(NilaiUTS)){
            this.NilaiUAS = NilaiUAS;
        }else{
            System.out.println("perubahan ditolak! nilai harus diantara 0 - 100");
        }
    }

    public double hitungNilaiAkhir(){
        return (NilaiUTS * 0.30) + (NilaiUAS * 0.40) + (NilaiTugas * 0.30); 
    }
    public String kelulusan(){
        if(hitungNilaiAkhir() >= 60){
            return "Lulus";
        }
        return "Tidak Lulus";
    }

    public void tampilData(){
        System.out.println("=============DATA MAHASISWA =============");
        System.out.println("NIM                : " + nim);
        System.out.println("Nama               : " + nama);
        System.out.println("Nilai Tugas        : "+ (int)NilaiTugas);
        System.out.println("Nilai UTS          : " + (int)NilaiUTS);
        System.out.println("Nilai UAS          : " + (int) NilaiUAS);
        System.out.println(" ");
        System.out.println("Nilai Akhir        : " + hitungNilaiAkhir());
        System.out.println("Status             : " + kelulusan());
    }
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa("20260801063", "Muhammad Dhafa Al'Ghifari", 80, 75, 90);

        mhs.tampilData();

        System.out.println();
        System.out.println("--- Uji validasi ---");
        mhs.setNilaiUAS(150);
        System.out.println("Nilai UAS tetap : " + (int) mhs.getNilaiUAS());
    }
}
