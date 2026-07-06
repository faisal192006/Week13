import java.util.ArrayList;

public class Perpustakaan {

    private ArrayList<Buku> daftarBuku;
    private ArrayList<Anggota> daftarAnggota;
    private ArrayList<Transaksi> daftarTransaksi;

    public Perpustakaan() {

        daftarBuku = new ArrayList<>();
        daftarAnggota = new ArrayList<>();
        daftarTransaksi = new ArrayList<>();

    }

    // =================== BUKU ===================

    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
    }

    public ArrayList<Buku> getDaftarBuku() {
        return daftarBuku;
    }

    public Buku cariBuku(String kode) {

        for (Buku buku : daftarBuku) {

            if (buku.getKode().equalsIgnoreCase(kode)) {
                return buku;
            }

        }

        return null;
    }

    // =================== ANGGOTA ===================

    public void tambahAnggota(Anggota anggota) {
        daftarAnggota.add(anggota);
    }

    public ArrayList<Anggota> getDaftarAnggota() {
        return daftarAnggota;
    }

    public Anggota cariAnggota(String id) {

        for (Anggota anggota : daftarAnggota) {

            if (anggota.getId().equalsIgnoreCase(id)) {
                return anggota;
            }

        }

        return null;
    }

    // =================== TRANSAKSI ===================

    public void tambahTransaksi(Transaksi transaksi) {
        daftarTransaksi.add(transaksi);
    }

    public ArrayList<Transaksi> getDaftarTransaksi() {
        return daftarTransaksi;
    }

    public Transaksi cariTransaksi(String id) {

        for (Transaksi transaksi : daftarTransaksi) {

            if (transaksi.getIdTransaksi().equalsIgnoreCase(id)) {
                return transaksi;
            }

        }

        return null;
    }

}