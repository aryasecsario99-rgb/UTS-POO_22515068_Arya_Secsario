public class Bioskop {
    private String namaBioskop;
    private String alamat;
    private Film[] daftarFilm;
    private Studio[] daftarStudio;
    private Tiket[] daftarTiket;
    private int jumlahFilm;
    private int jumlahStudio;
    private int jumlahTiket;
    private static final int MAKS_KAPASITAS = 100;

    public Bioskop() {
        this.namaBioskop = "";
        this.alamat = "";
        this.daftarFilm = new Film[MAKS_KAPASITAS];
        this.daftarStudio = new Studio[MAKS_KAPASITAS];
        this.daftarTiket = new Tiket[MAKS_KAPASITAS];
        this.jumlahFilm = 0;
        this.jumlahStudio = 0;
        this.jumlahTiket = 0;
    }

    public Bioskop(String namaBioskop, String alamat) {
        setNamaBioskop(namaBioskop);
        setAlamat(alamat);
        this.daftarFilm = new Film[MAKS_KAPASITAS];
        this.daftarStudio = new Studio[MAKS_KAPASITAS];
        this.daftarTiket = new Tiket[MAKS_KAPASITAS];
        this.jumlahFilm = 0;
        this.jumlahStudio = 0;
        this.jumlahTiket = 0;
    }

    public void tambahFilm(Film film) {
        if (film == null) {
            throw new IllegalArgumentException("Film tidak boleh null");
        }
        if (cariFilm(film.getIdFilm()) != null) {
            throw new IllegalArgumentException("Film dengan ID " + film.getIdFilm() + " sudah ada");
        }
        if (jumlahFilm >= MAKS_KAPASITAS) {
            throw new IllegalStateException("Kapasitas daftar film penuh");
        }
        daftarFilm[jumlahFilm] = film;
        jumlahFilm++;
    }

    public void tambahStudio(Studio studio) {
        if (studio == null) {
            throw new IllegalArgumentException("Studio tidak boleh null");
        }
        if (cariStudio(studio.getIdStudio()) != null) {
            throw new IllegalArgumentException("Studio dengan ID " + studio.getIdStudio() + " sudah ada");
        }
        if (jumlahStudio >= MAKS_KAPASITAS) {
            throw new IllegalStateException("Kapasitas daftar studio penuh");
        }
        daftarStudio[jumlahStudio] = studio;
        jumlahStudio++;
    }

    public void pesanTiket(String idTiket, String namaPenonton, int nomorKursi, String idFilm, String idStudio) {
        Film film = cariFilm(idFilm);
        if (film == null) {
            throw new IllegalArgumentException("Film dengan ID " + idFilm + " tidak ditemukan");
        }

        Studio studio = cariStudio(idStudio);
        if (studio == null) {
            throw new IllegalArgumentException("Studio dengan ID " + idStudio + " tidak ditemukan");
        }

        if (nomorKursi <= 0 || nomorKursi > studio.getKapasitas()) {
            throw new IllegalArgumentException("Nomor kursi tidak valid untuk studio ini");
        }

        for (int i = 0; i < jumlahTiket; i++) {
            Tiket t = daftarTiket[i];
            if (t.getStudio().getIdStudio().equals(idStudio) && t.getNomorKursi() == nomorKursi) {
                throw new IllegalArgumentException("Kursi nomor " + nomorKursi + " di studio " + idStudio + " sudah dipesan");
            }
        }

        int tiketDiStudio = 0;
        for (int i = 0; i < jumlahTiket; i++) {
            if (daftarTiket[i].getStudio().getIdStudio().equals(idStudio)) {
                tiketDiStudio++;
            }
        }
        if (tiketDiStudio >= studio.getKapasitas()) {
            throw new IllegalStateException("Kapasitas studio " + idStudio + " sudah penuh");
        }

        double harga = film.getHargaTiket();
        Tiket tiket = new Tiket(idTiket, namaPenonton, nomorKursi, harga, "Dipesan", film, studio);
        
        if (jumlahTiket >= MAKS_KAPASITAS) {
            throw new IllegalStateException("Kapasitas daftar tiket penuh");
        }
        daftarTiket[jumlahTiket] = tiket;
        jumlahTiket++;
    }

    public void batalkanPemesanan(String idTiket) {
        Tiket tiket = cariTiket(idTiket);
        if (tiket == null) {
            throw new IllegalArgumentException("Tiket dengan ID " + idTiket + " tidak ditemukan");
        }
        tiket.batalkanTiket();
    }

    public Film cariFilm(String idFilm) {
        for (int i = 0; i < jumlahFilm; i++) {
            if (daftarFilm[i].getIdFilm().equals(idFilm)) {
                return daftarFilm[i];
            }
        }
        return null;
    }

    public Studio cariStudio(String idStudio) {
        for (int i = 0; i < jumlahStudio; i++) {
            if (daftarStudio[i].getIdStudio().equals(idStudio)) {
                return daftarStudio[i];
            }
        }
        return null;
    }

    public Tiket cariTiket(String idTiket) {
        for (int i = 0; i < jumlahTiket; i++) {
            if (daftarTiket[i].getIdTiket().equals(idTiket)) {
                return daftarTiket[i];
            }
        }
        return null;
    }

    public void tampilkanFilm() {
        System.out.println("=== DAFTAR FILM ===");
        if (jumlahFilm == 0) {
            System.out.println("Belum ada film.");
        } else {
            for (int i = 0; i < jumlahFilm; i++) {
                System.out.println("--- Film " + (i + 1) + " ---");
                daftarFilm[i].tampilkanInfo();
                System.out.println();
            }
        }
    }

    public void tampilkanStudio() {
        System.out.println("=== DAFTAR STUDIO ===");
        if (jumlahStudio == 0) {
            System.out.println("Belum ada studio.");
        } else {
            for (int i = 0; i < jumlahStudio; i++) {
                System.out.println("--- Studio " + (i + 1) + " ---");
                daftarStudio[i].tampilkanInfo();
                System.out.println();
            }
        }
    }

    public void tampilkanTiket() {
        System.out.println("=== DAFTAR TIKET ===");
        if (jumlahTiket == 0) {
            System.out.println("Belum ada tiket.");
        } else {
            for (int i = 0; i < jumlahTiket; i++) {
                System.out.println("--- Tiket " + (i + 1) + " ---");
                daftarTiket[i].tampilkanInfo();
                System.out.println();
            }
        }
    }

    public void tampilkanLaporan() {
        System.out.println("=== LAPORAN BIOSKOP ===");
        System.out.println("Nama Bioskop : " + namaBioskop);
        System.out.println("Alamat       : " + alamat);
        System.out.println();
        System.out.println("Jumlah Film  : " + jumlahFilm);
        System.out.println("Jumlah Studio: " + jumlahStudio);
        System.out.println("Jumlah Tiket : " + jumlahTiket);
        System.out.println();

        double totalPendapatan = 0;
        int tiketDikonfirmasi = 0;
        int tiketDibatalkan = 0;

        for (int i = 0; i < jumlahTiket; i++) {
            Tiket t = daftarTiket[i];
            if (t.getStatus().equals("Dikonfirmasi")) {
                totalPendapatan += t.getHarga();
                tiketDikonfirmasi++;
            } else if (t.getStatus().equals("Dibatalkan")) {
                tiketDibatalkan++;
            }
        }

        System.out.println("--- RINGKASAN TRANSAKSI ---");
        System.out.println("Tiket Dikonfirmasi : " + tiketDikonfirmasi);
        System.out.println("Tiket Dibatalkan   : " + tiketDibatalkan);
        System.out.println("Total Pendapatan   : Rp" + String.format("%,.0f", totalPendapatan));
    }

    public String getNamaBioskop() {
        return namaBioskop;
    }

    public void setNamaBioskop(String namaBioskop) {
        if (namaBioskop == null || namaBioskop.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama bioskop tidak boleh kosong");
        }
        this.namaBioskop = namaBioskop;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        if (alamat == null || alamat.trim().isEmpty()) {
            throw new IllegalArgumentException("Alamat tidak boleh kosong");
        }
        this.alamat = alamat;
    }

    public Film[] getDaftarFilm() {
        return daftarFilm;
    }

    public Studio[] getDaftarStudio() {
        return daftarStudio;
    }

    public Tiket[] getDaftarTiket() {
        return daftarTiket;
    }

    public int getJumlahFilm() {
        return jumlahFilm;
    }

    public int getJumlahStudio() {
        return jumlahStudio;
    }

    public int getJumlahTiket() {
        return jumlahTiket;
    }
}