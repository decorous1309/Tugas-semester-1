
import java.util.Scanner;

public class Soal3 {

    // Function menghitung nilai akhir
    static double hitungNilaiAkhir(
            double kuis,
            double uts,
            double uas,
            double rataTugas) {

        double NA = (0.35 * kuis)
                  + (0.15 * uts)
                  + (0.30 * uas)
                  + (0.20 * rataTugas);

        return NA;
    }

    // Function menentukan status kelulusan
    static String tentukanStatus(double NA) {

        if (NA > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

        String pilihan;

        do {

            System.out.println("\n=== DATA MAHASISWA ===");

            System.out.print("Masukkan nama: ");
            String nama = input.next();

            // Input nilai kuis
            double kuis;

            do {
                System.out.print("Nilai Kuis: ");
                kuis = input.nextDouble();

                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }

            } while (kuis < 0 || kuis > 100);

            // Input nilai UTS
            double uts;

            do {
                System.out.print("Nilai UTS: ");
                uts = input.nextDouble();

                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }

            } while (uts < 0 || uts > 100);

            // Input nilai UAS
            double uas;

            do {
                System.out.print("Nilai UAS: ");
                uas = input.nextDouble();

                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }

            } while (uas < 0 || uas > 100);

            // Input 5 nilai tugas
            double totalTugas = 0;

            for (int i = 0; i < 5; i++) {

                double tugas;

                do {
                    System.out.print("Nilai Tugas ke-" + (i + 1) + ": ");
                    tugas = input.nextDouble();

                    if (tugas < 0 || tugas > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }

                } while (tugas < 0 || tugas > 100);

                totalTugas += tugas;
            }

            // Menghitung rata-rata tugas
            double rataTugas = totalTugas / 5;

            // Memanggil function
            double NA = hitungNilaiAkhir(kuis, uts, uas, rataTugas);

            String status = tentukanStatus(NA);

            // Menghitung jumlah mahasiswa
            jumlahMahasiswa++;

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            // Output hasil mahasiswa
            System.out.println("\n=== HASIL NILAI ===");
            System.out.println("Nama: " + nama);
            System.out.println("Rata-rata Tugas: " + rataTugas);
            System.out.println("Nilai Akhir: " + NA);
            System.out.println("Status: " + status);

            // Menanyakan mahasiswa berikutnya
            System.out.print("\nTambah mahasiswa? (y/t): ");
            pilihan = input.next();

        } while (pilihan.equalsIgnoreCase("y"));

        // Rekap akhir
        System.out.println("\n=== REKAP AKHIR ===");
        System.out.println("Jumlah mahasiswa: " + jumlahMahasiswa);
        System.out.println("Jumlah lulus: " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        input.close();
    }
}
