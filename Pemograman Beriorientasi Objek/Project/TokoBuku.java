import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class TokoBuku {
    private static final Scanner input = new Scanner(System.in);

    private static final int BATAS_DISKON_BESAR = 100_000;
    private static final int BATAS_DISKON_KECIL = 50_000;
    private static final int PERSEN_DISKON_BESAR = 10;
    private static final int PERSEN_DISKON_KECIL = 5;

    static class ItemBelanja {
        final Buku buku;
        int jumlah;

        ItemBelanja(Buku buku, int jumlah) {
            this.buku = buku;
            this.jumlah = jumlah;
        }

        int subtotal() {
            return buku.getHarga() * jumlah;
        }
    }

    private static String rp(int nominal) {
        return "Rp" + String.format(Locale.forLanguageTag("id-ID"), "%,d", nominal);
    }

    private static int bacaInt(String pesan) {
        while (true) {
            System.out.print(pesan);
            String baris = input.nextLine().trim();
            try {
                return Integer.parseInt(baris);
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid!");
            }
        }
    }

    private static boolean bacaYaTidak(String pesan) {
        while (true) {
            System.out.print(pesan);
            String baris = input.nextLine().trim().toLowerCase();
            if (baris.equals("y") || baris.equals("ya")) {
                return true;
            }
            if (baris.equals("n") || baris.equals("t") || baris.equals("tidak")) {
                return false;
            }
            System.out.println("Ketik y (ya) atau n (tidak)!");
        }
    }

    private static ItemBelanja cariItem(List<ItemBelanja> keranjang, Buku buku) {
        for (ItemBelanja item : keranjang) {
            if (item.buku == buku) {
                return item;
            }
        }
        return null;
    }

    static int hitungDiskon(int subtotal) {
        if (subtotal >= BATAS_DISKON_BESAR) {
            return subtotal * PERSEN_DISKON_BESAR / 100;
        } else if (subtotal >= BATAS_DISKON_KECIL) {
            return subtotal * PERSEN_DISKON_KECIL / 100;
        }
        return 0;
    }

    static void lihatBuku(Buku[] daftar) {
        // Lebar kolom menyesuaikan isi data
        int lebarJudul = "Judul".length();
        int lebarHarga = "Harga".length();
        for (Buku b : daftar) {
            lebarJudul = Math.max(lebarJudul, b.getJudul().length());
            lebarHarga = Math.max(lebarHarga, rp(b.getHarga()).length());
        }

        String garis = "+" + "-".repeat(4)
                + "+" + "-".repeat(lebarJudul + 2)
                + "+" + "-".repeat(lebarHarga + 2)
                + "+" + "-".repeat(6) + "+";
        String format = "| %2s | %-" + lebarJudul + "s | %" + lebarHarga + "s | %4s |%n";

        System.out.println("\n=== DAFTAR BUKU ===");
        System.out.println(garis);
        System.out.printf(format, "No", "Judul", "Harga", "Stok");
        System.out.println(garis);
        for (int i = 0; i < daftar.length; i++) {
            Buku b = daftar[i];
            System.out.printf(format, i + 1, b.getJudul(), rp(b.getHarga()), b.getStok());
        }
        System.out.println(garis);
    }

    static void cetakStruk(List<ItemBelanja> keranjang, int subtotal, int diskon, int total, int bayar) {
        System.out.println("\n===== STRUK BELANJA =====");
        for (int i = 0; i < keranjang.size(); i++) {
            ItemBelanja item = keranjang.get(i);
            System.out.printf("%d. %s%n", i + 1, item.buku.getJudul());
            System.out.printf("   %s x %d = %s%n",
                    rp(item.buku.getHarga()), item.jumlah, rp(item.subtotal()));
        }
        System.out.println("-------------------------");
        System.out.println("Subtotal  : " + rp(subtotal));
        System.out.println("Diskon    : " + rp(diskon));
        System.out.println("Total     : " + rp(total));
        System.out.println("Bayar     : " + rp(bayar));
        System.out.println("Kembalian : " + rp(bayar - total));
        System.out.println("=========================");
        System.out.println("   Terima kasih!");
    }

    static void tambahKeKeranjang(Buku[] daftar, List<ItemBelanja> keranjang) {
        lihatBuku(daftar);

        int nomor = bacaInt("Pilih nomor buku (1-" + daftar.length + "): ");
        if (nomor < 1 || nomor > daftar.length) {
            System.out.println("Nomor buku tidak tersedia!");
            return;
        }

        Buku buku = daftar[nomor - 1];
        ItemBelanja itemAda = cariItem(keranjang, buku);
        int sudahDiKeranjang = (itemAda == null) ? 0 : itemAda.jumlah;
        int tersedia = buku.getStok() - sudahDiKeranjang;

        int jumlah = bacaInt("Jumlah beli: ");
        if (jumlah <= 0 || jumlah > tersedia) {
            System.out.println("Jumlah tidak valid atau stok tidak cukup! (tersedia: " + tersedia + ")");
            return;
        }

        if (itemAda == null) {
            keranjang.add(new ItemBelanja(buku, jumlah));
        } else {
            itemAda.jumlah += jumlah;
        }
        System.out.println("Ditambahkan ke keranjang: " + buku.getJudul() + " x " + jumlah);
    }

    static void beliBuku(Buku[] daftar) {
        List<ItemBelanja> keranjang = new ArrayList<>();

        boolean tambahLagi;
        do {
            tambahKeKeranjang(daftar, keranjang);
            tambahLagi = bacaYaTidak("Tambah belanjaan lagi? (y/n): ");
        } while (tambahLagi);

        if (keranjang.isEmpty()) {
            System.out.println("Keranjang kosong, transaksi dibatalkan.");
            return;
        }

        int subtotal = 0;
        for (ItemBelanja item : keranjang) {
            subtotal += item.subtotal();
        }
        int diskon = hitungDiskon(subtotal);
        int total = subtotal - diskon;
        System.out.println("\nTotal bayar: " + rp(total));

        int bayar = bacaInt("Uang bayar: Rp");
        if (bayar < total) {
            System.out.println("Uang tidak cukup! Transaksi dibatalkan.");
            return;
        }

        for (ItemBelanja item : keranjang) {
            item.buku.kurangiStok(item.jumlah);
        }
        cetakStruk(keranjang, subtotal, diskon, total, bayar);
    }

    static void tambahStok(Buku[] daftar) {
        lihatBuku(daftar);
        int nomor = bacaInt("Pilih nomor buku (1-" + daftar.length + "): ");
        int jumlah = bacaInt("Jumlah tambah stok: ");
        if (nomor < 1 || nomor > daftar.length || jumlah <= 0) {
            System.out.println("Input tidak valid!");
            return;
        }

        Buku buku = daftar[nomor - 1];
        buku.tambahStok(jumlah);
        System.out.println("Stok sekarang: " + buku.getStok());
    }

    public static void main(String[] args) {
        Buku[] daftarBuku = {
                new Buku("Laut Bercerita", 156_000, 10),
                new Buku("Hujan", 98_000, 15),
                new Buku("Sarjana Kertas", 125_000, 20),
                new Buku("Sisi Tergelap Surga", 140_000, 50 )
        };

        int pilihan;
        do {
            System.out.println("\n==== Toko Buku ====");
            System.out.println("1. Lihat buku");
            System.out.println("2. Beli buku");
            System.out.println("3. Tambah stok");
            System.out.println("4. Keluar");
            pilihan = bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1 -> lihatBuku(daftarBuku);
                case 2 -> beliBuku(daftarBuku);
                case 3 -> tambahStok(daftarBuku);
                case 4 -> System.out.println("Terima kasih!");
                default -> System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 4);

        input.close();
    }
}