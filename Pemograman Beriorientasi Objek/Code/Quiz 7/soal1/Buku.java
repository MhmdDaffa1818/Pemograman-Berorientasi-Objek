public class Buku{
    String judul;
    String penulis;
    int tahunTerbit;

    public Buku(String judul, String penulis, int tahunTerbit){
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilanInfo(){
        System.out.println("Judul           : " + judul);
        System.out.println("Penulis         : " + penulis);
        System.out.println("Tahun terbit    : " + tahunTerbit);
        System.out.println(" ");
    }

    public static void main(String[] args) {
        Buku buku1 = new Buku("Sisi Tergelap Surga", "Bryan", 2025);
        Buku buku2 = new Buku("Laut Bercerita", "Leila S. Chuidori", 2020);

        System.out.println("======== Daftar Buku ========");
        buku1.tampilanInfo();
        buku2.tampilanInfo();
        System.out.println("==============================");
    }
}