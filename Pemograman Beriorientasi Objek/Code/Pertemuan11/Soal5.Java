import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();
                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil " + a + " / " + b + " = " + hasil);
                break; // pembagian berhasil, keluar dari loop
            } catch (InputMismatchException e) {
                System.out.println("Error: input harus berupa angka bulat!");
                sc.nextLine(); // buang input yang salah agar tidak infinite loop
            } catch (ArithmeticException e) {
                System.out.println("Error: pembagi (b) tidak boleh 0!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}