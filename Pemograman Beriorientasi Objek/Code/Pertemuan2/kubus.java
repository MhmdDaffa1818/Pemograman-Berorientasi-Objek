import java.util.*;


public class kubus{
    public static void main(String[] args) {
        Double Sisi, Volume, LuasPermukaan;

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Sisi kubus: ");
        Sisi = input.nextDouble();
        
        Volume = Sisi * Sisi * Sisi;
        LuasPermukaan = 6 * Sisi;
        
        System.out.println("Sisi Kubus: " + Sisi + "cm");
        System.out.println("Volume Kubus: " + Volume + "cm");
        System.out.println("Luas Permukaan: " + LuasPermukaan + "cm");

        input.close();
    }
}