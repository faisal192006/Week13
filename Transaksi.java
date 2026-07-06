public class Transaksi {

    private String idTransaksi;
    private Buku buku;
    private Anggota anggota;
    private int lamaPinjam;
    private boolean sudahKembali;

    public Transaksi(String idTransaksi, Buku buku, Anggota anggota, int lamaPinjam) {
        this.idTransaksi = idTransaksi;
        this.buku = buku;
        this.anggota = anggota;
        this.lamaPinjam = lamaPinjam;
        this.sudahKembali = false;
    }

    public String getIdTransaksi() {
        return idTransaksi;
    }

    public Buku getBuku() {
        return buku;
    }

    public Anggota getAnggota() {
        return anggota;
    }

    public boolean isSudahKembali() {
        return sudahKembali;
    }

    public void kembalikan() {
        sudahKembali = true;
    }

    public int hitungDenda() {
        return anggota.hitungDenda(lamaPinjam);
    }

    @Override
    public String toString() {
        return idTransaksi + " | " +
                buku.getJudul() + " | " +
                anggota.getNama();
    }

}