import java.util.Scanner;
public class Percobaan3 {
    static double hitungLaba(double saldo, double persentase, int tahun) {
        if (tahun == 0) {
            return saldo;
        } else {
            return (1 + persentase) *
                    hitungLaba(saldo, persentase, tahun - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal, laba;
        int tahun;
        System.out.print("Jumlah saldo awal: ");
        saldoAwal = sc.nextDouble();
        System.out.print("Lama investasi(tahun): ");
        tahun = sc.nextInt();
        System.out.print("Besar laba: ");
        laba = sc.nextDouble();
        System.out.print("Jumlah saldo setelah " + tahun + " tahun: ");
        System.out.println(hitungLaba(saldoAwal, laba, tahun));
    }
}