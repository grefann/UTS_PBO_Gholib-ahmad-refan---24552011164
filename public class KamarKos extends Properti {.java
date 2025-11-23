public class KamarKos extends Properti {
    private String fasilitas;

    public KamarKos(String kode, String alamat, double harga, String fasilitas) {
        super(kode, alamat, harga);
        this.fasilitas = fasilitas;
    }

    public String getFasilitas() { return fasilitas; }
    public void setFasilitas(String fasilitas) { this.fasilitas = fasilitas; }

    public void tampilkanInfoKos() {
        tampilkanInfo();
        System.out.println("Fasilitas     : " + fasilitas);
    }
}
