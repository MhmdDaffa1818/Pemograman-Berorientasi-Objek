import java.util.Scanner;
public class soal4 {
    public static void main(String[] args) {
        int hari;
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka 0-6: ");
        hari = input.nextInt();

        if(hari == 0){
            System.out.println("Anda memilih " + hari + " adalah hari Minggu");
        }else if(hari == 1){
            System.out.println("Anda memilih " + hari + " adalah hari Senin");
        }else if(hari == 2){
            System.out.println("Anda memilih " + hari + " adalah hari Selasa");
        }else if (hari == 3){
            System.out.println("Anda memilih " + hari + " adalah hari Rabu");
        }else if (hari == 4){
            System.out.println("Anda memilih " + hari + " adalah hari Kamis");
        }else if (hari == 5){
            System.out.println("Anda memilih " + hari + " adalah hari Jumat");
        }else if(hari == 6){
            System.out.println("Anda memilih " + hari + " adalah hari Sabtu");
        }else{
            System.out.println("Jalankan program kembali dan pilihlah angka 0 - 6");
        }
        input.close();
    }
}
