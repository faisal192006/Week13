public class Dosen extends Anggota {

    public Dosen(String id, String nama) {
        super(id, nama);
    }

    @Override
    public int hitungDenda(int hariTelat) {

        if (hariTelat <= 30) {
            return 0;
        }

        return (hariTelat - 30) * 500;
    }

    @Override
    public String toString() {
        return "Dosen : " + id + " - " + nama;
    }
}