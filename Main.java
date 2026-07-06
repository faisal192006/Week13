import java.util.Scanner;
import java.io.*;

public class Main {

    static Scanner input = new Scanner(System.in);
    static Perpustakaan perpustakaan = new Perpustakaan();

    public static void main(String[] args) {

        int pilih;

        do {

            System.out.println("\n=================================");
            System.out.println("   SISTEM PERPUSTAKAAN STEIN");
            System.out.println("=================================");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tambah Anggota");
            System.out.println("3. Pinjam Buku");
            System.out.println("4. Kembalikan Buku (Hitung Denda)");
            System.out.println("5. Tampilkan Semua Buku");
            System.out.println("6. Tampilkan Semua Anggota");
            System.out.println("7. Simpan Data ke File");
            System.out.println("8. Muat Data dari File");
            System.out.println("0. Keluar");
            System.out.print("Pilih Menu : ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                case 1:
                    tambahBuku();
                    break;

                case 2:
                    tambahAnggota();
                    break;

                case 3:
                    pinjamBuku();
                    break;

                case 4:
                    kembalikanBuku();
                    break;

                case 5:
                    tampilBuku();
                    break;

                case 6:
                    tampilAnggota();
                    break;

                case 7:
                    simpanData();
                    break;

                case 8:
                    muatData();
                    break;

                case 0:
                    System.out.println("Terima kasih...");
                    break;

                default:
                    System.out.println("Menu tidak tersedia.");

            }

        } while (pilih != 0);

    }

    // ================= TAMBAH BUKU =================

    static void tambahBuku() {

        System.out.print("Kode Buku    : ");
        String kode = input.nextLine().trim();

        System.out.print("Judul Buku   : ");
        String judul = input.nextLine();

        System.out.print("Penulis      : ");
        String penulis = input.nextLine();

        System.out.print("Stok         : ");
        int stok = input.nextInt();
        input.nextLine();

        Buku buku = new Buku(kode, judul, penulis, stok);

        perpustakaan.tambahBuku(buku);

        System.out.println("\nBuku berhasil ditambahkan");
        System.out.println(buku);

    }

    // ================= TAMBAH ANGGOTA =================

    static void tambahAnggota() {

        System.out.println("\nTipe Anggota");
        System.out.println("1. Mahasiswa");
        System.out.println("2. Dosen");
        System.out.print("Pilih : ");

        int tipe = input.nextInt();
        input.nextLine();

        System.out.print("ID Anggota : ");
        String id = input.nextLine();

        System.out.print("Nama       : ");
        String nama = input.nextLine();

        if (tipe == 1) {

            Mahasiswa mhs = new Mahasiswa(id, nama);
            perpustakaan.tambahAnggota(mhs);

            System.out.println("Mahasiswa berhasil ditambahkan.");

        } else {

            Dosen dosen = new Dosen(id, nama);
            perpustakaan.tambahAnggota(dosen);

            System.out.println("Dosen berhasil ditambahkan.");

        }

    }

    // ================= PINJAM =================

    static void pinjamBuku() {

        System.out.print("ID Transaksi : ");
        String id = input.nextLine();

        System.out.print("Kode Buku : ");
        String kode = input.nextLine();

        System.out.print("ID Anggota : ");
        String anggota = input.nextLine();

        System.out.print("Lama Pinjam (hari) : ");
        int hari = input.nextInt();
        input.nextLine();

        Buku buku = perpustakaan.cariBuku(kode);
        Anggota anggotaPinjam = perpustakaan.cariAnggota(anggota);

        if (buku == null || anggotaPinjam == null) {

            System.out.println("Data tidak ditemukan.");
            return;

        }

        Transaksi transaksi = new Transaksi(id, buku, anggotaPinjam, hari);

        perpustakaan.tambahTransaksi(transaksi);

        System.out.println("Peminjaman berhasil.");

    }

    // ================= KEMBALIKAN =================

    static void kembalikanBuku() {

        System.out.print("ID Transaksi : ");

        String id = input.nextLine();

        Transaksi transaksi = perpustakaan.cariTransaksi(id);

        if (transaksi == null) {

            System.out.println("Transaksi tidak ditemukan.");
            return;

        }

        transaksi.kembalikan();

        int denda = transaksi.hitungDenda();

        System.out.println("\nBuku berhasil dikembalikan.");

        if (denda == 0) {

            System.out.println("Tidak Telat");
            System.out.println("Denda : Rp0");

        } else {

            System.out.println("Denda : Rp" + denda);

        }

    }

    // ================= TAMPIL BUKU =================

    static void tampilBuku() {

        System.out.println("\n===== DAFTAR BUKU =====");

        for (Buku buku : perpustakaan.getDaftarBuku()) {

            System.out.println(buku);

        }

    }

    // ================= TAMPIL ANGGOTA =================

    static void tampilAnggota() {

        System.out.println("\n===== DAFTAR ANGGOTA =====");

        for (Anggota anggota : perpustakaan.getDaftarAnggota()) {

            System.out.println(anggota);

        }

    }
    static void simpanData() {

    // coding simpan

}

static void muatData() {

    // coding baca file

}

}