public class Penyewa {
    private String nama;
    private String nik;
    private KamarKos kamar; // Association: penyewa menempati satu kamar kos

    public Penyewa(String nama, String nik, KamarKos kamar) {
        this.nama = nama;
        this.nik = nik;
        this.kamar = kamar;
    }

    public void tampilkanDataPenyewa() {
        System.out.println("Nama Penyewa  : " + nama);
        System.out.println("NIK           : " + nik);
        System.out.println("Menempati Kamar:");
        kamar.tampilkanInfoKos();
    }
}
