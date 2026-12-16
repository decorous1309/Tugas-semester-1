import java.util.Scanner;
public class PenganganUAS3 {
    // FUNCTION 1: Mencari jam kerja terbanyak
    static int cariJamTerbanyak(int[] jamKerja) {

        int terbesar = jamKerja[0];

        for (int i = 1; i < jamKerja.length; i++) {

            if (jamKerja[i] > terbesar) {
                terbesar = jamKerja[i];
            }
        }

        return terbesar;
    }

    // FUNCTION 2: Menentukan status lembur
    static String tentukanStatusLembur(int totalJam) {

        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // DEKLARASI VARIABEL
        int jumlahPegawai;

        // INPUT JUMLAH PEGAWAI
        do {
            System.out.print("Masukkan jumlah pegawai: ");
            jumlahPegawai = input.nextInt();

            if (jumlahPegawai <= 0) {
                System.out.println("Jumlah pegawai harus lebih dari 0!");
            }

        } while (jumlahPegawai <= 0);

        // DEKLARASI ARRAY
        String[] nama = new String[jumlahPegawai];

        int[][] jamKerja = new int[jumlahPegawai][5];

        int[] totalPerHari = new int[5];

        // INPUT DATA PEGAWAI
        for (int i = 0; i < jumlahPegawai; i++) {

            System.out.println("\nPegawai ke-" + (i + 1));

            System.out.print("Masukkan nama: ");
            nama[i] = input.next();

            for (int j = 0; j < 5; j++) {

                int jam;

                System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                jam = input.nextInt();

                // VALIDASI JAM KERJA
                while (jam < 0 || jam > 12) {

                    System.out.println("Jam tidak valid, ulangi!");

                    System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                    jam = input.nextInt();
                }

                // MENYIMPAN DATA KE ARRAY
                jamKerja[i][j] = jam;

                // MENJUMLAHKAN JAM SETIAP HARI
                totalPerHari[j] += jam;
            }
        }

        // OUTPUT TABEL REKAP JAM KERJA
        System.out.println("\n==============================================================");
        System.out.println("                 REKAP JAM KERJA PEGAWAI");
        System.out.println("==============================================================");

        System.out.printf("%-12s %8s %8s %8s %8s %8s%n",
                "Nama", "Hari 1", "Hari 2", "Hari 3", "Hari 4", "Hari 5");

        System.out.println("--------------------------------------------------------------");

        for (int i = 0; i < jumlahPegawai; i++) {

            System.out.printf("%-12s", nama[i]);

            for (int j = 0; j < 5; j++) {

                System.out.printf("%8d", jamKerja[i][j]);
            }

            System.out.println();
        }

        System.out.println("--------------------------------------------------------------");

        // OUTPUT TOTAL SETIAP KOLOM
        System.out.printf("%-12s", "TOTAL");

        for (int j = 0; j < 5; j++) {

            System.out.printf("%8d", totalPerHari[j]);
        }

        System.out.println();

        System.out.println("==============================================================");

        // REKAP SETIAP PEGAWAI
        System.out.println("\n              REKAP DATA SETIAP PEGAWAI");
        System.out.println("==============================================================");

        for (int i = 0; i < jumlahPegawai; i++) {

            int totalJam = 0;

            // Menghitung total jam satu pegawai
            for (int j = 0; j < 5; j++) {

                totalJam += jamKerja[i][j];
            }

            // Memanggil function pertama
            int terbanyak = cariJamTerbanyak(jamKerja[i]);

            // Memanggil function kedua
            String status = tentukanStatusLembur(totalJam);

            System.out.println("\nNama: " + nama[i]);
            System.out.println("Total jam kerja: " + totalJam);
            System.out.println("Jam kerja terbanyak: " + terbanyak);
            System.out.println("Status: " + status);
        }

        // MENCARI HARI DENGAN TOTAL JAM TERTINGGI
        int hariTertinggi = 0;

        for (int j = 1; j < 5; j++) {

            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {

                hariTertinggi = j;
            }
        }

        System.out.println("\n==============================================================");
        System.out.println("Hari dengan total jam kerja tertinggi: Hari ke-"
                + (hariTertinggi + 1));
        System.out.println("Total jam: " + totalPerHari[hariTertinggi]);
        System.out.println("==============================================================");

        input.close();
    }
}
