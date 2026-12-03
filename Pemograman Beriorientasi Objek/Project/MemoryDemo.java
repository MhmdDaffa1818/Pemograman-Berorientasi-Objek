import java.util.List;
import java.util.stream.Collectors;

public class MemoryDemo {
    private static final String GARIS = "  +" + "-".repeat(38) + "+";

    // Kedalaman pemanggilan, dipakai untuk indentasi trace PUSH/POP
    private static int kedalaman = 0;

    // ---------- Helper tampilan ----------

    private static void judul(String teks) {
        System.out.println("\n==================================================");
        System.out.println(" " + teks);
        System.out.println("==================================================");
    }

    private static String indent() {
        return "  ".repeat(kedalaman);
    }

    // Frame baru dimasukkan ke stack
    private static void push(String pemanggilan) {
        System.out.println(indent() + "[PUSH] " + pemanggilan);
        kedalaman++;
    }

    // Frame dikeluarkan dari stack
    private static void pop(String nama, String hasil) {
        kedalaman--;
        System.out.println(indent() + "[POP ] " + nama + " -> return " + hasil);
    }

    // Menampilkan isi call stack yang SEBENARNYA dari JVM
    private static void cetakCallStack() {
        List<String> frames = StackWalker.getInstance().walk(s -> s
                .skip(1) // lewati frame cetakCallStack() itu sendiri
                .map(f -> f.getMethodName() + "()  [baris " + f.getLineNumber() + "]")
                .collect(Collectors.toList()));

        System.out.println(indent() + "Isi call stack JVM saat ini (atas = frame yang sedang berjalan):");
        for (int i = 0; i < frames.size(); i++) {
            System.out.println(indent() + "  " + (i == 0 ? "-> " : "   ") + frames.get(i));
        }
    }

    private static void gambarFrame(String nama, String... isi) {
        System.out.println(GARIS);
        System.out.printf("  | %-36s |%n", nama);
        for (String baris : isi) {
            System.out.printf("  |   %-34s |%n", baris);
        }
        System.out.println(GARIS);
    }

    // Identitas objek di heap (Java tidak membuka alamat asli, jadi dipakai identityHashCode)
    private static String alamat(Buku b) {
        return "@" + Integer.toHexString(System.identityHashCode(b));
    }

    private static String info(Buku b) {
        return "Buku" + alamat(b) + " {judul=\"" + b.getJudul() + "\", stok=" + b.getStok() + "}";
    }

    private static void gambarReferensi(String frameAtas, String varAtas, Buku refAtas,
                                        String frameBawah, String varBawah, Buku refBawah) {
        System.out.println("  STACK (referensi)                         HEAP (objek)");
        System.out.println("  " + frameAtas);
        System.out.printf("    %-5s = %-10s ----------> %s%n", varAtas, alamat(refAtas), info(refAtas));
        System.out.println("  " + frameBawah);
        System.out.printf("    %-5s = %-10s ----------> %s%n", varBawah, alamat(refBawah), info(refBawah));
    }

    // =====================================================================
    // A. A TYPICAL CALLING SEQUENCE
    // =====================================================================

    public static void urutanPemanggilan() {
        judul("A. TYPICAL CALLING SEQUENCE");
        System.out.println("Setiap pemanggilan method: caller mem-PUSH frame baru ke stack,");
        System.out.println("method dieksekusi, lalu nilai dikembalikan dan frame di-POP.\n");

        kedalaman = 0;
        Buku buku = new Buku("Laut Bercerita", 156_000, 10);
        int jumlah = 2;
        System.out.println("Skenario: membeli " + jumlah + " buku \"" + buku.getJudul() + "\"\n");

        int total = prosesTransaksi(buku, jumlah);

        System.out.println("\nDi frame pemanggil: total = Rp" + total);
        System.out.println("Semua frame sudah di-POP, kembali ke menu utama.");
    }

    private static int prosesTransaksi(Buku buku, int jumlah) {
        push("prosesTransaksi(buku=\"" + buku.getJudul() + "\", jumlah=" + jumlah + ")");
        int subtotal = hitungSubtotal(buku.getHarga(), jumlah);
        int total = hitungTotalAkhir(subtotal);
        pop("prosesTransaksi", String.valueOf(total));
        return total;
    }

    private static int hitungSubtotal(int harga, int jumlah) {
        push("hitungSubtotal(harga=" + harga + ", jumlah=" + jumlah + ")");
        int hasil = harga * jumlah;
        pop("hitungSubtotal", String.valueOf(hasil));
        return hasil;
    }

    private static int hitungTotalAkhir(int subtotal) {
        push("hitungTotalAkhir(subtotal=" + subtotal + ")");
        int diskon = hitungDiskon(subtotal);
        int total = subtotal - diskon;
        pop("hitungTotalAkhir", String.valueOf(total));
        return total;
    }

    private static int hitungDiskon(int subtotal) {
        push("hitungDiskon(subtotal=" + subtotal + ")");
        cetakCallStack(); // titik terdalam: tampilkan seluruh stack
        int diskon = TokoBuku.hitungDiskon(subtotal);
        pop("hitungDiskon", String.valueOf(diskon));
        return diskon;
    }

    // =====================================================================
    // B. CALL FRAMES - SIMPLE VARIABLES
    // =====================================================================

    public static void variabelSederhana() {
        judul("B. CALL FRAMES - SIMPLE VARIABLES (pass by value)");
        System.out.println("Variabel sederhana (int, double, boolean, dll) disimpan LANGSUNG di dalam frame.");
        System.out.println("Saat dikirim sebagai argumen, yang diserahkan adalah SALINAN nilainya.\n");

        int harga = 100_000;
        System.out.println("Di frame variabelSederhana(): harga = " + harga);

        System.out.println("\nSaat terapkanDiskon(harga) dipanggil, isi stack:");
        gambarFrame("terapkanDiskon()", "total = " + harga + "   <- salinan");
        gambarFrame("variabelSederhana()", "harga = " + harga + "   <- asli");

        int hasil = terapkanDiskon(harga);

        System.out.println("\nSetelah terapkanDiskon() selesai, frame-nya di-POP:");
        gambarFrame("variabelSederhana()", "harga = " + harga + "   <- tetap", "hasil = " + hasil);

        System.out.println("\nKesimpulan: mengubah 'total' di dalam method TIDAK mengubah 'harga' milik pemanggil.");
    }

    private static int terapkanDiskon(int total) {
        System.out.println("\n  Di dalam terapkanDiskon(): total (salinan) = " + total);
        total = total - TokoBuku.hitungDiskon(total);
        System.out.println("  total diubah menjadi " + total + " (hanya berlaku di frame ini)");
        return total;
    }

    // =====================================================================
    // C. CALL FRAMES - REFERENCE VARIABLES
    // =====================================================================

    public static void variabelReferensi() {
        judul("C. CALL FRAMES - REFERENCE VARIABLES");
        System.out.println("Objek dibuat di HEAP. Variabel di frame hanya menyimpan REFERENSI ke objek itu.");
        System.out.println("Saat dikirim sebagai argumen, yang disalin adalah referensinya, bukan objeknya.");
        System.out.println("(Kode @... diambil dari identityHashCode sebagai pengenal objek di heap.)\n");

        Buku buku = new Buku("Buku Demo", 50_000, 5); // objek khusus demo, stok toko tidak berubah
        System.out.println("Di frame variabelReferensi(): buku -> " + info(buku));

        // Kasus 1: mengubah ISI objek lewat referensi
        System.out.println("\n--- Kasus 1: mengubah ISI objek lewat referensi ---");
        System.out.println("Saat tambahStokLewatReferensi(buku, 3) dipanggil:");
        gambarReferensi("tambahStokLewatReferensi()", "b", buku, "variabelReferensi()", "buku", buku);
        tambahStokLewatReferensi(buku, 3);
        System.out.println("Kembali di variabelReferensi(): buku -> " + info(buku));
        System.out.println("=> Stok ikut berubah, karena 'b' dan 'buku' menunjuk objek yang SAMA.");

        // Kasus 2: mengganti referensi di dalam method
        System.out.println("\n--- Kasus 2: mengganti REFERENSI di dalam method ---");
        gantiReferensi(buku);
        System.out.println("Kembali di variabelReferensi(): buku -> " + info(buku));
        System.out.println("=> 'buku' tetap menunjuk objek semula; yang diganti hanya salinan referensi 'b'.");
        System.out.println("   Objek \"Buku Pengganti\" tidak dirujuk siapa pun lagi, sehingga menjadi");
        System.out.println("   kandidat Garbage Collector untuk dibersihkan dari heap.");
    }

    private static void tambahStokLewatReferensi(Buku b, int jumlah) {
        System.out.println("\n  Di dalam tambahStokLewatReferensi(): b -> " + info(b));
        b.tambahStok(jumlah);
        System.out.println("  Setelah b.tambahStok(" + jumlah + "):    b -> " + info(b));
    }

    private static void gantiReferensi(Buku b) {
        Buku lama = b; // hanya untuk menggambar: referensi milik pemanggil yang masih menunjuk objek lama
        System.out.println("Sebelum diganti, b -> " + info(b));

        b = new Buku("Buku Pengganti", 1, 1); // b kini menunjuk objek baru di heap

        System.out.println("Sesudah b = new Buku(...), isi stack:");
        gambarReferensi("gantiReferensi()", "b", b, "variabelReferensi()", "buku", lama);
        System.out.println();
    }

    // =====================================================================
    // D. MULTILEVEL INHERITANCE
    // =====================================================================

    public static void pewarisan() {
        judul("D. MULTILEVEL INHERITANCE: Produk -> Buku -> Novel");
        System.out.println("Satu objek Novel di heap berisi field dari Produk, Buku, dan Novel.\n");

        StringBuilder rantai = new StringBuilder();
        for (Class<?> c = Novel.class; c != null; c = c.getSuperclass()) {
            rantai.append(c.getSimpleName());
            if (c.getSuperclass() != null) rantai.append(" -> ");
        }
        System.out.println("Rantai class: " + rantai + "\n");

        Novel novel = new Novel("Hujan", 98_000, 15, "Fiksi Ilmiah");
        System.out.println("novel.getJudul()      [level 1, Produk] = " + novel.getJudul());
        System.out.println("novel.getHarga()      [level 1, Produk] = " + novel.getHarga());
        System.out.println("novel.deskripsiBuku() [level 2, Buku]   = " + novel.deskripsiBuku());
        System.out.println("novel.getGenre()      [level 3, Novel]  = " + novel.getGenre());
        System.out.println("novel.deskripsiNovel()[level 3, Novel]  = " + novel.deskripsiNovel());
        novel.tambahStok(5);
        System.out.println("novel.tambahStok(5)   [level 1, Produk] -> stok = " + novel.getStok());
    }

    // =====================================================================

    public static void jalankanSemua() {
        urutanPemanggilan();
        variabelSederhana();
        variabelReferensi();
        pewarisan();
    }
}