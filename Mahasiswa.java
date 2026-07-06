public class Mahasiswa extends Anggota {

    public Mahasiswa(String id, String nama) {
        super(id, nama);
    }

    @Override
    public int hitungDenda(int hariTelat) {

        if (hariTelat <= 7) {
            return 0;
        }

        return (hariTelat - 7) * 1000;
    }

    @Override
    public String toString() {
        return "Mahasiswa : " + id + " - " + nama;
    }
}