import java.util.Scanner;
import java.util.Arrays;
public class RekapLaundry15 {
    public static void main(String[] args) {
        int[][] data = dataBerat();
        Arrays.toString(data);
    }
    static int[][] dataBerat ( ){
        Scanner fr = new Scanner (System.in);
        System.out.println("Pilih input atau data tetap (input/data tetap):");
        String input = fr.nextLine();
        int [][] berat = new int[4][6];
        if (input.equalsIgnoreCase("input")){
            for (int i = 0; i <= 6 ; i++ ){
                System.out.println("input layanan hari ke-"+ i );
                for (int j = 0; j <= 4; j++){
                    System.out.println("input berat :");
                    berat [i][j] = fr.nextInt();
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
    static void munculData (){

    }
    static int totalPerLayanan(int[][] data, int idxLayanan){
        int total = 0

        return total
    }
    static int totalTertinggi (){

    }
    static int  hariTersibuk(int[][] data) {

    }
    static int totalTabel (){

    }
}