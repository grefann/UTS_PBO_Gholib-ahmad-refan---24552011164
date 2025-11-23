public class Kontrakan extends Properti {
    private int jumlahKamar;

    public Kontrakan(String kode, String alamat, double harga, int jumlahKamar) {
        super(kode, alamat, harga);
        this.jumlahKamar = jumlahKamar;
    }

    public int getJumlahKamar() { return jumlahKamar; }
    public void setJumlahKamar(int jumlahKamar) { this.jumlahKamar = jumlahKamar; }

    public void tampilkanInfoKontrakan() {
        tampilkanInfo();
        System.out.println("Jumlah Kamar  : " + jumlahKamar);
    }
}
