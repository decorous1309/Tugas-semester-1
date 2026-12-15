import java.util.Scanner;

public class RekapLaundry15 {
    private static final String[] LAYANAN = {
        "Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"
    };
    private static final int[] HARGA_PER_KG = {6000, 8000, 5000, 12000};
    private static final String[] HARI = {
        "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"
    };

    public static void main(String[] args) {
        int[][] data = dataBerat();
        munculData(data);

        int layananTertinggi = 0;
        for (int i = 0; i < data.length; i++) {
            int totalLayanan = totalPerLayanan(data, i);
            System.out.printf("%s: %d kg, pendapatan Rp%d%n",
                    LAYANAN[i], totalLayanan, totalLayanan * HARGA_PER_KG[i]);
            if (totalLayanan > totalPerLayanan(data, layananTertinggi)) {
                layananTertinggi = i;
            }
        }

        System.out.printf("Layanan dengan total tertinggi: %s (%d kg)%n",
                LAYANAN[layananTertinggi], totalTertinggi(data));
        System.out.printf("Hari tersibuk: %s%n", HARI[hariTersibuk(data)]);
        System.out.printf("Total berat: %d kg%n", totalTabel(data));
    }

    static int[][] dataBerat() {
        Scanner fr = new Scanner (System.in);
        System.out.println("Pilih input atau data tetap (input/data tetap):");
        String input = fr.nextLine();
        int[][] berat = new int[4][6];
        if (input.equalsIgnoreCase("input")){
            for (int i = 0; i < berat.length; i++) {
                System.out.println("Input berat " + LAYANAN[i] + ":");
                for (int j = 0; j < berat[i].length; j++) {
                    System.out.print(HARI[j] + ": ");
                    berat[i][j] = fr.nextInt();
                }
            }
        }else {
            berat = new int[][] {
                {12,15,10,18,20,25},
                {20,18,22,15,30,35},
                {8,5,10,7,6,12},
                {3,6,2,5,8,10},
            };
        }
        fr.close();
        return berat;
    }

    static void munculData(int[][] data) {
        System.out.println("Berat laundry per layanan dan hari:");
        System.out.print("Layanan");
        for (String hari : HARI) {
            System.out.printf("%12s", hari);
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s", LAYANAN[i]);
            for (int berat : data[i]) {
                System.out.printf("%12d", berat);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int berat : data[idxLayanan]) {
            total += berat;
        }
        return total;
    }

    static int totalTertinggi(int[][] data) {
        int tertinggi = 0;
        for (int i = 0; i < data.length; i++) {
            tertinggi = Math.max(tertinggi, totalPerLayanan(data, i));
        }
        return tertinggi;
    }

    static int hariTersibuk(int[][] data) {
        int hariTersibuk = 0;
        int totalTertinggi = 0;
        for (int hari = 0; hari < data[0].length; hari++) {
            int totalHari = 0;
            for (int[] layanan : data) {
                totalHari += layanan[hari];
            }
            if (totalHari > totalTertinggi) {
                totalTertinggi = totalHari;
                hariTersibuk = hari;
            }
        }
        return hariTersibuk;
    }

    static int totalTabel(int[][] data) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += totalPerLayanan(data, i);
        }
        return total;
    }
}