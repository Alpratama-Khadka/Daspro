import java.util.Scanner;
public class HitungBalok03 {
    static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) +
                hitungLuas(p, t) +
                hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol, lp;

        System.out.print("Masukan Panjang: ");
        p = input.nextInt();

        System.out.print("Masukan lebar: ");
        l = input.nextInt();

        System.out.print("Masukan tinggi: ");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas persegi panjang adalah: " + L);
        vol = hitungVolume(t, p, l);
        System.out.println("Volume balok adalah " + vol);
        lp = hitungLuasPermukaanBalok(p, l, t);
        System.out.println("Luas permukaan balok adalah " + lp);

        input.close();
    }
}