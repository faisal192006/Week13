import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Buku> daftarBuku = new ArrayList<>();
        daftarBuku.add(new Buku("Pemrograman 2", 4));
        daftarBuku.add(new Buku("Novel", 2));
        daftarBuku.add(new Buku("Jurnal", 5));

        BukuFileIO.simpanKeFile(daftarBuku, "daftar_buku.txt");

        List<Buku> daftarBukuDariFile = BukuFileIO.bacaDariFile("daftar_buku.txt");
        for (Buku buku: daftarBukuDariFile) {
            System.out.println("Judul: " + buku.getJudul() + ", Stok: " + buku.getStok());
        }
    }
}