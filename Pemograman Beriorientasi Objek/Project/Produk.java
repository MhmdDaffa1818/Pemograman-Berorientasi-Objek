// LEVEL 1 (induk paling atas): data dan stok untuk semua barang yang dijual.
public class Produk{
    private final String judul;
    private final int harga;
    private int stok;

    public Produk(String judul, int harga, int stok){
        this.judul = judul;
        this.harga = harga;
        this.stok = stok;
    }

    public String getJudul(){return judul;}
    public int getHarga(){return harga;}
    public int getStok(){return stok;}

    public void kurangiStok(int jumlah){
        if(jumlah <= 0 || jumlah > stok){
            throw new IllegalArgumentException("Jumlah tidak valid atau tidak cukup");
        }
        stok-= jumlah;
    }
    public void tambahStok(int jumlah){
        if(jumlah <= 0){
            throw new IllegalArgumentException("jumlah Stok harus lebih dari 0");
        }
        stok+= jumlah;
    }
}