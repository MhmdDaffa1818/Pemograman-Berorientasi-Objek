
import java.util.Scanner;

public class prismaSegitiga { // Deklarasi class utama, nama class harus sama dengan nama file
    public static void main(String[] args) {
        Double alas, tinggi, tinggiprisma; // Deklarasi variabel bertipe Double untuk menyimpan alas, tinggi segitiga, dan tinggi prisma
        Double luasAlas, Volume;  //Deklarasi variabel untuk menyimpan hasil luas alas dan volume prisma

        Scanner Input = new Scanner(System.in); // Membuat objek Scanner bernama "Input" untuk membaca data dari input pengguna

        System.out.print("Masukkan Alas: ");
        alas = Input.nextDouble(); //Membaca angka desimal yang diketik user dan menyimpannya ke variabel alas

        System.out.print("Masukkan Tinggi: ");
        tinggi = Input.nextDouble(); // Membaca input tinggi segitiga dari user

        System.out.print("Masukkan Tinggi Prisma: ");
        tinggiprisma = Input.nextDouble(); // Membaca input tinggi prisma dari user

        Volume = alas * tinggiprisma; // Menghitung volume prisma (perhatikan: rumus ini belum mengalikan luas alas segitiga, lihat catatan di bawah)
        luasAlas  = 0.5 * alas * tinggiprisma; // Menghitung luas alas (perhatikan: di sini memakai tinggiprisma, seharusnya memakai tinggi segitiga)

        System.out.println(" ");
        System.out.println("===========================");
        System.out.println(" ");
        System.out.println("Volume Prisma : " + Volume); // Menampilkan hasil volume prisma ke layar
        System.out.println("Luas Alas Prisma : " + luasAlas); // Menampilkan hasil luas alas prisma ke layar

        Input.close(); // Menutup objek Scanner agar tidak terjadi resource leak
    }
}
