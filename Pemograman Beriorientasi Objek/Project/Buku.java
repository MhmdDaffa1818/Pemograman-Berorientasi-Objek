// LEVEL 2: Buku mewarisi Produk
public class Buku extends Produk {
    public Buku(String judul, int harga, int stok) {
        super(judul, harga, stok);
    }

    public String deskripsiBuku() {
        return "Buku \"" + getJudul() + "\"";
    }
}