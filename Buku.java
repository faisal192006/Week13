public class Buku {

    private String kode;
    private String judul;
    private String penulis;
    private int stok;

    // Constructor
    public Buku(String kode, String judul, String penulis, int stok) {
        this.kode = kode;
        this.judul = judul;
        this.penulis = penulis;
        this.stok = stok;
    }

    // Getter
    public String getKode() {
        return kode;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public int getStok() {
        return stok;
    }

    // Setter
    public void setStok(int stok) {
        this.stok = stok;
    }

    @Override
    public String toString() {
        return "[" + kode + "] " + judul + " - " + penulis + " (stok: " + stok + ")";
    }
}