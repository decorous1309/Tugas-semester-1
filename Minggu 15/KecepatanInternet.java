import java.util.Scanner;

public class KecepatanInternet {
    public static void main(String[] args) {
        int jumlahGagal = 0;
        double[] hasilUji = new double[5];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < hasilUji.length; i++) {
            System.out.println("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji [i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
        System.out.println("Test Gagal: " + jumlahGagal);
        System.out.println("Rata-rata: " + hitungRataRata(hasilUji, jumlahGagal) + " Mbps");
        sc.close();
    }

    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;
        for (double nilai : hasilUji){
            if (nilai != 0) {
                total += nilai;
            }
        }

        if (jumlahBerhasil == 0) {
            return 0;
        }
        return total / jumlahBerhasil;
    }
}
