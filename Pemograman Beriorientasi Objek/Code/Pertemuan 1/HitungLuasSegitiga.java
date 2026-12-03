public class HitungLuasSegitiga {
    static double hitungluas(double alas, double tinggi){
        return 0.5 *alas*tinggi;
    }
    public static void main(String[] args) {
        double alas = 10;
        double tinggi = 5;
        double luas = hitungluas(alas, tinggi);
        System.out.println("Alas = " + alas + " , Tinggi = " + tinggi);
        System.out.println("Luas Segitiga = " + luas);
    }
}
