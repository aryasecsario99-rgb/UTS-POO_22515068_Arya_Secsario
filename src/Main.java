import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private Scanner scanner;
    private Bioskop bioskop;
    private StackRiwayat riwayat;

    public Main() {
        this.scanner = new Scanner(System.in);
        this.bioskop = new Bioskop("Bioskop Jaya", "Jl. Merdeka No. 123, Jakarta");
        this.riwayat = new StackRiwayat(50);
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.jalankan();
    }

    public void jalankan() {
        int pilihan = -1;
        while (pilihan != 0) {
            tampilkanMenu();
            try {
                System.out.print("Pilih menu: ");
                pilihan = scanner.nextInt();
                scanner.nextLine(); // consume newline
                prosesPilihan(pilihan);
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid! Masukkan angka.");
                scanner.nextLine(); // clear buffer
            } catch (IllegalStateException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }
        System.out.println("Terima kasih telah menggunakan sistem bioskop!");
    }

    public void tampilkanMenu() {
        System.out.println("================================");
        System.out.println("   SISTEM MANAJEMEN BIOSKOP     ");
        System.out.println("================================");
        System.out.println("1.  Tambah Film");
        System.out.println("2.  Tampilkan Film");
        System.out.println("3.  Tambah Studio");
        System.out.println("4.  Tampilkan Studio");
        System.out.println("5.  Pesan Tiket");
        System.out.println("6.  Tampilkan Tiket");
        System.out.println("7.  Cari Film");
        System.out.println("8.  Cari Tiket");
        System.out.println("9.  Batalkan Pemesanan");
        System.out.println("10. Tampilkan Riwayat");
        System.out.println("11. Laporan Bioskop");
        System.out.println("0.  Keluar");
        System.out.println("================================");
    }

    public void prosesPilihan(int pilihan) {
        switch (pilihan) {
            case 1:
                inputFilm();
                break;
            case 2:
                bioskop.tampilkanFilm();
                break;
            case 3:
                inputStudio();
                break;
            case 4:
                bioskop.tampilkanStudio();
                break;
            case 5:
                inputPemesanan();
                break;
            case 6:
                bioskop.tampilkanTiket();
                break;
            case 7:
                cariFilm();
                break;
            case 8:
                cariTiket();
                break;
            case 9:
                batalkanPemesanan();
                break;
            case 10:
                tampilkanRiwayat();
                break;
            case 11:
                bioskop.tampilkanLaporan();
                break;
            case 0:
                // Exit handled in main loop
                break;
            default:
                System.out.println("Pilihan tidak tersedia!");
        }
    }

    public void inputFilm() {
        System.out.println("--- TAMBAH FILM ---");
        System.out.print("ID Film: ");
        String idFilm = scanner.nextLine().trim();
        System.out.print("Judul: ");
        String judul = scanner.nextLine().trim();
        System.out.print("Genre: ");
        String genre = scanner.nextLine().trim();
        System.out.print("Durasi (menit): ");
        int durasi = scanner.nextInt();
        System.out.print("Batas Usia: ");
        int batasUsia = scanner.nextInt();
        System.out.print("Harga Tiket: ");
        double hargaTiket = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        Film film = new Film(idFilm, judul, genre, durasi, batasUsia, hargaTiket);
        bioskop.tambahFilm(film);
        riwayat.push("Tambah film: " + judul + " (" + idFilm + ")");
        System.out.println("Film berhasil ditambahkan!");
    }

    public void inputStudio() {
        System.out.println("--- TAMBAH STUDIO ---");
        System.out.print("ID Studio: ");
        String idStudio = scanner.nextLine().trim();
        System.out.print("Nama Studio: ");
        String namaStudio = scanner.nextLine().trim();
        System.out.print("Kapasitas: ");
        int kapasitas = scanner.nextInt();
        scanner.nextLine(); // consume newline

        Studio studio = new Studio(idStudio, namaStudio, kapasitas);
        bioskop.tambahStudio(studio);
        riwayat.push("Tambah studio: " + namaStudio + " (" + idStudio + ")");
        System.out.println("Studio berhasil ditambahkan!");
    }

    public void inputPemesanan() {
        System.out.println("--- PESAN TIKET ---");
        System.out.print("ID Tiket: ");
        String idTiket = scanner.nextLine().trim();
        System.out.print("Nama Penonton: ");
        String namaPenonton = scanner.nextLine().trim();
        System.out.print("Nomor Kursi: ");
        int nomorKursi = scanner.nextInt();
        System.out.print("ID Film: ");
        String idFilm = scanner.next();
        System.out.print("ID Studio: ");
        String idStudio = scanner.next();
        scanner.nextLine(); // consume newline

        bioskop.pesanTiket(idTiket, namaPenonton, nomorKursi, idFilm, idStudio);
        riwayat.push("Pesan tiket: " + idTiket + " untuk " + namaPenonton);
        System.out.println("Tiket berhasil dipesan!");
    }

    public void cariFilm() {
        System.out.println("--- CARI FILM ---");
        System.out.print("ID Film: ");
        String idFilm = scanner.nextLine().trim();

        Film film = bioskop.cariFilm(idFilm);
        if (film != null) {
            System.out.println("Film ditemukan:");
            film.tampilkanInfo();
        } else {
            System.out.println("Film dengan ID " + idFilm + " tidak ditemukan.");
        }
    }

    public void cariTiket() {
        System.out.println("--- CARI TIKET ---");
        System.out.print("ID Tiket: ");
        String idTiket = scanner.nextLine().trim();

        Tiket tiket = bioskop.cariTiket(idTiket);
        if (tiket != null) {
            System.out.println("Tiket ditemukan:");
            tiket.tampilkanInfo();
        } else {
            System.out.println("Tiket dengan ID " + idTiket + " tidak ditemukan.");
        }
    }

    public void batalkanPemesanan() {
        System.out.println("--- BATALKAN PEMESANAN ---");
        System.out.print("ID Tiket: ");
        String idTiket = scanner.nextLine().trim();

        bioskop.batalkanPemesanan(idTiket);
        riwayat.push("Batalkan tiket: " + idTiket);
        System.out.println("Pemesanan berhasil dibatalkan!");
    }

    public void tampilkanRiwayat() {
        riwayat.tampilkan();
    }

    public void tampilkanLaporan() {
        bioskop.tampilkanLaporan();
    }
}