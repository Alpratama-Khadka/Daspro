
import java.util.Scanner;

public class tugas1 {

    static int hitungRekursif(int n) {
        if (n == 0) {
            return 0;
        } else {
            return (2 * n - 1) + hitungRekursif(n - 1);
        }
    }

    static int hitungIteratif(int n) {
        int total = 0;

        for (int i = 1; i <= n; i++) {
            total += (2 * i - 1);
        }

        return total;
    }

    static String buatDeret(int n) {
        String deret = "";

        for (int i = 1; i <= n; i++) {
            deret += (2 * i - 1);

            if (i < n) {
                deret += " + ";
            }
        }

        return deret;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        if (n < 0 || n > 100) {
            System.out.println("Input tidak valid.");
        } else {
            System.out.println("\nRekursif:");
            System.out.println(
                buatDeret(n) + " = " + hitungRekursif(n)
            );

            System.out.println("\nIteratif:");
            System.out.println(
                buatDeret(n) + " = " + hitungIteratif(n)
            );
        }

        sc.close();
    }
}
