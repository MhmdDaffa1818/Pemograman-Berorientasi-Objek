import java.util.Scanner;

public class soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka1, angka2;

        System.out.print("Masukkan angka pertama: ");
        angka1 = input.nextInt();

        System.out.print("Masukkan angka kedua: ");
        angka2 = input.nextInt();

        if(angka1 > angka2){
            System.out.println("Angka terbesar adalah " + angka1);
        }else if(angka2 > angka1){
            System.out.println("Angka terbesar adalah " + angka2);
        }else{
            System.out.println("Kedua angka sama sama besar");
        }
        input.close();
    }
}