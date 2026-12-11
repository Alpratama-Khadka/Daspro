public class PengunjungCafe03 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int h : harga) {
            total += h;
        }

        return total;
    }

    public static void main(String[] args) {

        System.out.println("Pengujian 1 argumen:");
        System.out.println("Total belanja: Rp" + hitungTotalBelanja(15000));

        System.out.println("\nPengujian 3 argumen:");
        System.out.println("Total belanja: Rp" + hitungTotalBelanja(15000, 20000, 10000));

        System.out.println("\nPengujian 5 argumen:");
        System.out.println("Total belanja: Rp" + hitungTotalBelanja(15000, 20000, 10000, 12000, 18000));
    }
}