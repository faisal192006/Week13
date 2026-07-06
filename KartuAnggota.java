public class KartuAnggota {

    private String nomorKartu;
    private Anggota anggota;

    public KartuAnggota(String nomorKartu, Anggota anggota) {
        this.nomorKartu = nomorKartu;
        this.anggota = anggota;
    }

    public String getNomorKartu() {
        return nomorKartu;
    }

    public Anggota getAnggota() {
        return anggota;
    }

    @Override
    public String toString() {
        return nomorKartu + " - " + anggota.getNama();
    }
}