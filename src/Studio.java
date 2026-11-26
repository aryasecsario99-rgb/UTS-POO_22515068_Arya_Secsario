public class Studio {
    private String idStudio;
    private String namaStudio;
    private int kapasitas;

    public Studio() {
        this.idStudio = "";
        this.namaStudio = "";
        this.kapasitas = 0;
    }

    public Studio(String idStudio, String namaStudio, int kapasitas) {
        setIdStudio(idStudio);
        setNamaStudio(namaStudio);
        setKapasitas(kapasitas);
    }

    public String getIdStudio() {
        return idStudio;
    }

    public void setIdStudio(String idStudio) {
        if (idStudio == null || idStudio.trim().isEmpty()) {
            throw new IllegalArgumentException("ID studio tidak boleh kosong");
        }
        this.idStudio = idStudio;
    }

    public String getNamaStudio() {
        return namaStudio;
    }

    public void setNamaStudio(String namaStudio) {
        if (namaStudio == null || namaStudio.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama studio tidak boleh kosong");
        }
        this.namaStudio = namaStudio;
    }

    public int getKapasitas() {
        return kapasitas;
    }

    public void setKapasitas(int kapasitas) {
        if (kapasitas <= 0) {
            throw new IllegalArgumentException("Kapasitas harus lebih dari 0");
        }
        this.kapasitas = kapasitas;
    }

    public void tampilkanInfo() {
        System.out.println("ID Studio   : " + idStudio);
        System.out.println("Nama Studio : " + namaStudio);
        System.out.println("Kapasitas   : " + kapasitas + " kursi");
    }
}