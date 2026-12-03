import java.util.Scanner;
public class soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka;

        System.out.print("Masukkan angka: ");
        angka = input.nextInt();

        if(angka % 2 == 0){
            System.out.println("Angka anda " + angka +  " adalah bilangan genap");
        }else{
            System.out.println("Angka anda " + angka +  " adalah bilangan ganjil");
        }
    }
}
