public class Tiket {
    private String idTiket;
    private String namaPenonton;
    private int nomorKursi;
    private double harga;
    private String status;
    private Film film;
    private Studio studio;

    public Tiket() {
        this.idTiket = "";
        this.namaPenonton = "";
        this.nomorKursi = 0;
        this.harga = 0.0;
        this.status = "Dipesan";
        this.film = null;
        this.studio = null;
    }

    public Tiket(String idTiket, String namaPenonton, int nomorKursi, double harga, String status, Film film, Studio studio) {
        setIdTiket(idTiket);
        setNamaPenonton(namaPenonton);
        setNomorKursi(nomorKursi);
        setHarga(harga);
        setStatus(status);
        setFilm(film);
        setStudio(studio);
    }

    public void konfirmasiTiket() {
        setStatus("Dikonfirmasi");
    }

    public void batalkanTiket() {
        setStatus("Dibatalkan");
    }

    public double hitungTotalHarga() {
        return harga;
    }

    public void tampilkanInfo() {
        System.out.println("=== INFO TIKET ===");
        System.out.println("ID Tiket     : " + idTiket);
        System.out.println("Nama Penonton: " + namaPenonton);
        System.out.println("Nomor Kursi  : " + nomorKursi);
        System.out.println("Harga        : Rp" + String.format("%,.0f", harga));
        System.out.println("Status       : " + status);
        System.out.println();
        if (film != null) {
            System.out.println("--- FILM ---");
            film.tampilkanInfo();
            System.out.println();
        }
        if (studio != null) {
            System.out.println("--- STUDIO ---");
            studio.tampilkanInfo();
        }
    }

    public void ubahStatus(String status) {
        setStatus(status);
    }

    public String getIdTiket() {
        return idTiket;
    }

    public void setIdTiket(String idTiket) {
        if (idTiket == null || idTiket.trim().isEmpty()) {
            throw new IllegalArgumentException("ID tiket tidak boleh kosong");
        }
        this.idTiket = idTiket;
    }

    public String getNamaPenonton() {
        return namaPenonton;
    }

    public void setNamaPenonton(String namaPenonton) {
        if (namaPenonton == null || namaPenonton.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama penonton tidak boleh kosong");
        }
        this.namaPenonton = namaPenonton;
    }

    public int getNomorKursi() {
        return nomorKursi;
    }

    public void setNomorKursi(int nomorKursi) {
        if (nomorKursi <= 0) {
            throw new IllegalArgumentException("Nomor kursi harus valid (lebih dari 0)");
        }
        this.nomorKursi = nomorKursi;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        if (harga <= 0) {
            throw new IllegalArgumentException("Harga tiket harus lebih dari 0");
        }
        this.harga = harga;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status tidak boleh kosong");
        }
        this.status = status;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        if (film == null) {
            throw new IllegalArgumentException("Tiket harus terhubung dengan film");
        }
        this.film = film;
    }

    public Studio getStudio() {
        return studio;
    }

    public void setStudio(Studio studio) {
        if (studio == null) {
            throw new IllegalArgumentException("Tiket harus terhubung dengan studio");
        }
        this.studio = studio;
    }
}