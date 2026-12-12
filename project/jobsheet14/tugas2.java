
import java.util.Scanner;

public class tugas2 {

    static double hitungDiskon(double harga, int tahap) {

        if (tahap == 0) {
            return harga;
        } else {
            double hargaBaru = harga * 0.90;

            System.out.printf(
                "Harga setelah diskon tahap %d: Rp%.2f%n",
                tahap, hargaBaru
            );

            return hitungDiskon(hargaBaru, tahap - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();

        System.out.print("Masukkan jumlah tahapan diskon: ");
        int tahap = sc.nextInt();

        if (hargaAwal < 0 || tahap < 0) {
            System.out.println("Input tidak valid.");
        } else {

            System.out.println();

            double hargaAkhir =
                    hitungDiskon(hargaAwal, tahap);

            System.out.printf(
                "%nHarga akhir: Rp%.2f%n",
                hargaAkhir
            );
        }

        sc.close();
    }
}
