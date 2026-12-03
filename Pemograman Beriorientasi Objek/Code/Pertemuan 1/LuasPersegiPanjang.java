public class LuasPersegiPanjang {
    static int hitungLuas(int panjang, int lebar){
        return panjang * lebar;
    }
    public static void main(String[] args) {
        int panjang = 8;
        int lebar = 4;

        int luas = hitungLuas(panjang, lebar);
        System.out.println("Panjang = " + panjang + " , Lebar = " + lebar);
        System.out.println("Luas Persegi panjang adalah = " + luas);
    }   
}
