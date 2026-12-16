
import java.util.Scanner;

public class Soal1 {

    // Function menghitung rata-rata
    static double hitungRataRata(int[] hasilUji, int jumlahGagal) {

        int total = 0;

        for (int i = 0; i < hasilUji.length; i++) {
            if (hasilUji[i] != 0) {
                total += hasilUji[i];
            }
        }

        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        if (jumlahBerhasil == 0) {
            return 0;
        }

        return (double) total / jumlahBerhasil;
    }

    // Function menentukan status
    static String tentukanStatus(double rataRata) {

        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] hasilUji = new int[5];
        int jumlahGagal = 0;

        // Input 5 hasil pengujian
        for (int i = 0; i < 5; i++) {

            System.out.print("Masukkan hasil uji ke-" + (i + 1) + ": ");
            hasilUji[i] = input.nextInt();

            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        // Memanggil function
        double rataRata = hitungRataRata(hasilUji, jumlahGagal);
        String status = tentukanStatus(rataRata);

        // Output
        System.out.println("\nJumlah uji gagal: " + jumlahGagal);
        System.out.println("Rata-rata kecepatan: " + rataRata);
        System.out.println("Status: " + status);

        input.close();
    }
}
