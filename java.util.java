import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<KamarKos> listKos = new ArrayList<>();
    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println("\n=== MENU APLIKASI KOS ===");
            System.out.println("1. Tambah Kamar Kos");
            System.out.println("2. Tampilkan Semua");
            System.out.println("3. Cari Kamar");
            System.out.println("4. Ubah Data");
            System.out.println("5. Cek Status (Jumlah Data)");
            System.out.println("6. Keluar");
            System.out.print("Pilih: ");
            pilihan = in.nextInt();

            switch (pilihan) {
                case 1 -> tambahKos();
                case 2 -> tampilkanSemua();
                case 3 -> cariKos();
                case 4 -> ubahKos();
                case 5 -> System.out.println("Jumlah data: " + listKos.size());
            }
        } while (pilihan != 6);
    }

    static void tambahKos() {
        System.out.print("Kode: "); String kode = in.next();
        System.out.print("Alamat: "); String alamat = in.next();
        System.out.print("Harga: "); double harga = in.nextDouble();
        System.out.print("Fasilitas: "); String fasilitas = in.next();

        listKos.add(new KamarKos(kode, alamat, harga, fasilitas));
        System.out.println("Data berhasil ditambahkan!");
    }

    static void tampilkanSemua() {
        if (listKos.isEmpty()) {
            System.out.println("Belum ada data.");
            return;
        }
        for (KamarKos kos : listKos) {
            kos.tampilkanInfoKos();
            System.out.println("-----------------------");
        }
    }

    static void cariKos() {
        System.out.print("Masukkan kode: ");
        String kode = in.next();
        for (KamarKos kos : listKos) {
            if (kos.getKode().equalsIgnoreCase(kode)) {
                kos.tampilkanInfoKos();
                return;
            }
        }
        System.out.println("Data tidak ditemukan.");
    }

    static void ubahKos() {
        System.out.print("Masukkan kode yang ingin diubah: ");
        String kode = in.next();
        for (KamarKos kos : listKos) {
            if (kos.getKode().equalsIgnoreCase(kode)) {
                System.out.print("Alamat baru: "); kos.setAlamat(in.next());
                System.out.print("Harga baru: "); kos.setHarga(in.nextDouble());
                System.out.print("Fasilitas baru: "); kos.setFasilitas(in.next());
                System.out.println("Data berhasil diubah!");
                return;
            }
        }
        System.out.println("Data tidak ditemukan.");
    }
}
