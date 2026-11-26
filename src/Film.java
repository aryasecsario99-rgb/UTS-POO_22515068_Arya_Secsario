public class Film {
    private String idFilm;
    private String judul;
    private String genre;
    private int durasi;
    private int batasUsia;
    private double hargaTiket;

    public Film() {
        this.idFilm = "";
        this.judul = "";
        this.genre = "";
        this.durasi = 0;
        this.batasUsia = 0;
        this.hargaTiket = 0.0;
    }

    public Film(String idFilm, String judul, String genre, int durasi, int batasUsia, double hargaTiket) {
        setIdFilm(idFilm);
        setJudul(judul);
        this.genre = genre;
        setDurasi(durasi);
        setBatasUsia(batasUsia);
        setHargaTiket(hargaTiket);
    }

    public void ubahInformasi(String idFilm, String judul, String genre, int durasi, int batasUsia, double hargaTiket) {
        setIdFilm(idFilm);
        setJudul(judul);
        this.genre = genre;
        setDurasi(durasi);
        setBatasUsia(batasUsia);
        setHargaTiket(hargaTiket);
    }

    public void ubahHarga(double hargaTiket) {
        setHargaTiket(hargaTiket);
    }

    public void tampilkanInfo() {
        System.out.println("ID Film     : " + idFilm);
        System.out.println("Judul       : " + judul);
        System.out.println("Genre       : " + genre);
        System.out.println("Durasi      : " + durasi + " menit");
        System.out.println("Batas Usia  : " + batasUsia + "+");
        System.out.println("Harga Tiket : Rp" + String.format("%,.0f", hargaTiket));
    }

    public boolean cekKelayakanUsia(int usiaPenonton) {
        return usiaPenonton >= batasUsia;
    }

    public String getIdFilm() {
        return idFilm;
    }

    public void setIdFilm(String idFilm) {
        if (idFilm == null || idFilm.trim().isEmpty()) {
            throw new IllegalArgumentException("ID film tidak boleh kosong");
        }
        this.idFilm = idFilm;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        if (judul == null || judul.trim().isEmpty()) {
            throw new IllegalArgumentException("Judul film tidak boleh kosong");
        }
        this.judul = judul;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getDurasi() {
        return durasi;
    }

    public void setDurasi(int durasi) {
        if (durasi <= 0) {
            throw new IllegalArgumentException("Durasi harus lebih dari 0");
        }
        this.durasi = durasi;
    }

    public int getBatasUsia() {
        return batasUsia;
    }

    public void setBatasUsia(int batasUsia) {
        if (batasUsia < 0) {
            throw new IllegalArgumentException("Batas usia tidak boleh negatif");
        }
        this.batasUsia = batasUsia;
    }

    public double getHargaTiket() {
        return hargaTiket;
    }

    public void setHargaTiket(double hargaTiket) {
        if (hargaTiket <= 0) {
            throw new IllegalArgumentException("Harga tiket harus lebih dari 0");
        }
        this.hargaTiket = hargaTiket;
    }
}