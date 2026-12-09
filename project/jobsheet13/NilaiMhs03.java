import java.util.Scanner;

public class NilaiMhs03 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String lanjut;

        do {
            System.out.print("\nMasukkan nama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis;
            while (true) {
                System.out.print("Nilai Kuis (0-100): ");
                kuis = sc.nextDouble();
                if (kuis >= 0 && kuis <= 100) break;
                System.out.println("Nilai tidak valid, ulangi!");
            }

            double uts;
            while (true) {
                System.out.print("Nilai UTS (0-100): ");
                uts = sc.nextDouble();
                if (uts >= 0 && uts <= 100) break;
                System.out.println("Nilai tidak valid, ulangi!");
            }

            double uas;
            while (true) {
                System.out.print("Nilai UAS (0-100): ");
                uas = sc.nextDouble();
                if (uas >= 0 && uas <= 100) break;
                System.out.println("Nilai tidak valid, ulangi!");
            }

            double[] tugas = new double[5];
            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                while (true) {
                    System.out.print("Nilai Tugas ke-" + (i + 1) + " (0-100): ");
                    tugas[i] = sc.nextDouble();
                    if (tugas[i] >= 0 && tugas[i] <= 100) {
                        totalTugas += tugas[i];
                        break;
                    }
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            }
            sc.nextLine();

            double rataTugas = totalTugas / 5.0;
            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.printf("Mahasiswa: %s | Nilai Akhir: %.2f | Status: %s%n", nama, na, status);

            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lanjut = sc.nextLine();

        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\n--- Rekap Akhir Kelas ---");
        System.out.println("Jumlah mahasiswa   : " + jumlahMahasiswa);
        System.out.println("Jumlah lulus       : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);

        sc.close();
    }
}