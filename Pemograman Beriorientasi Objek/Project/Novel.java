// LEVEL 3: Novel mewarisi Buku (dan lewat Buku, juga mewarisi Produk)
public class Novel extends Buku {
    private final String genre;

    public Novel(String judul, int harga, int stok, String genre) {
        super(judul, harga, stok);
        this.genre = genre;
    }

    public String getGenre() { return genre; }

    public String deskripsiNovel() {
        return "Novel " + genre + " berjudul \"" + getJudul() + "\"";
    }
}
