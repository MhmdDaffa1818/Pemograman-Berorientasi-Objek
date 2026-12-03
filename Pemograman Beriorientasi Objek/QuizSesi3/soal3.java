import java.util.Scanner;

public class soal3 {
    public static void main(String[] args) {
        int belanja, diskon, bayar;

        Scanner input = new Scanner(System.in);

        System.out.print("Total belanjaan: ");
        belanja = input.nextInt();

        if (belanja >= 500000) {
            diskon = 50000;
            System.out.println("Selamat anda mendapatkan diskon belanja senilai: " + diskon);
        } else if (belanja >= 100000) {
            diskon = 10000;
            System.out.println("Selamat anda mendapatkan diskon belanja senilai: " + diskon);
        } else {
            diskon = 0;
            System.out.println("Maaf anda tidak mendapatkan diskon");
        }

        bayar = belanja - diskon;
        System.out.println("Total yg harus dibayar: " + bayar);
        input.close();
    }
}