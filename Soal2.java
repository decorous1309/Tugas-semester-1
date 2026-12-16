
import java.util.Scanner;

public class Soal2 {

    // Function mencari jam kerja terbanyak
    static int cariJamTerbanyak(int[] jamKerja) {

        int terbesar = jamKerja[0];

        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbesar) {
                terbesar = jamKerja[i];
            }
        }

        return terbesar;
    }

    // Function menentukan status lembur
    static String tentukanStatusLembur(int totalJam) {

        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = input.nextInt();

        // Array untuk nama pegawai
        String[] nama = new String[jumlahPegawai];

        // Array dua dimensi untuk jam kerja
        int[][] jamKerja = new int[jumlahPegawai][5];

        // Array untuk total jam setiap hari
        int[] totalPerHari = new int[5];

        // Input data pegawai
        for (int i = 0; i < jumlahPegawai; i++) {

            System.out.println("\nPegawai ke-" + (i + 1));

            System.out.print("Masukkan nama: ");
            nama[i] = input.next();

            for (int j = 0; j < 5; j++) {

                System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                int jam = input.nextInt();

                // Validasi jam kerja
                while (jam < 0 || jam > 12) {

                    System.out.println("Jam tidak valid, ulangi!");

                    System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                    jam = input.nextInt();
                }

                jamKerja[i][j] = jam;

                // Menghitung total setiap hari
                totalPerHari[j] += jam;
            }
        }

        // Mengolah data setiap pegawai
        for (int i = 0; i < jumlahPegawai; i++) {

            int totalJam = 0;

            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }

            // Mengambil satu baris array pegawai
            int terbanyak = cariJamTerbanyak(jamKerja[i]);

            // Memanggil function status
            String status = tentukanStatusLembur(totalJam);

            System.out.println("\nNama: " + nama[i]);
            System.out.println("Total jam kerja: " + totalJam);
            System.out.println("Jam kerja terbanyak: " + terbanyak);
            System.out.println("Status: " + status);
        }

        // Menghitung hari dengan total jam tertinggi
        int hariTertinggi = 0;

        System.out.println("\nTotal jam kerja setiap hari:");

        for (int j = 0; j < 5; j++) {

            System.out.println("Hari ke-" + (j + 1) + ": " + totalPerHari[j]);

            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }

        System.out.println("\nHari dengan total jam tertinggi: Hari ke-"
                + (hariTertinggi + 1));

        input.close();
    }
}
