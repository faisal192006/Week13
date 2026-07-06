public class Anggota {

    protected String id;
    protected String nama;

    // Constructor
    public Anggota(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    // Akan dioverride
    public int hitungDenda(int hariTelat) {
        return 0;
    }

    @Override
    public String toString() {
        return id + " - " + nama;
    }
}