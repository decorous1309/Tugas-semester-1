import java.util.Scanner;
public class Pegawai_15 {
    public static void main (String[] args ) {
        Scanner fr = new Scanner (System.in);
        Scanner fhr = new Scanner (System.in);
        System.out.println("input jumlah pekerja: ");
        int jumlahPekerja = fr.nextInt();

        int[][] jam = new int[jumlahPekerja] [5];
        int[] totalHari = new int [5];
        for(int e=0;e<jumlahPekerja;e++){
			System.out.print("Input nama: ");
			String nama = fhr.nextLine();
			int totalJam = 0;
			for(int d=0;d<5;d++){
				int h = 0;
				while(true){
					System.out.print("Jam Kerja Harian "+(d+1)+": ");
					h = fr.nextInt();
					if(h<0||h>12){
						System.out.println("Input Tidak Valid!");
					}else{
						break;
					}
				}
				jam[e][d] = h;
				totalJam = totalJam+h;
				totalHari[d] = totalHari[d]+h;
			}
			int maxJam = findMaxHours(jam[e]);
			String status = determineOvertimeStatus(totalJam);
			System.out.println("nama pekerja: "+ nama);
			System.out.println("Max hour: "+maxJam);
			System.out.println("Overtime status: "+status);
        }
        //print dayTotals
		for(int d=0;d<5;d++){
			System.out.println("Total work hours of day "+(d+1)+": "+totalHari[d]);
		}
		//print highest day
		int max = totalHari[0];
		int idxMax = 0;
		for(int i=1;i<totalHari.length;i++){
			if(totalHari[i]>max){
				max=totalHari[i];
				idxMax=i;
			}
		}
		System.out.println("Max hours from all employees: "+max+", at day "+(idxMax+1));
    	fr.close();
		fhr.close();
	}
    static int findMaxHours(int[] workHours){
		int max = workHours[0];
		for(int i=1;i<workHours.length;i++){
			if(workHours[i]>max){
				max=workHours[i];
			}
		}
		return max;
		
	}
    static String determineOvertimeStatus(int totalHours){
		if(totalHours>40)
			return "OVERTIME";
		else
			return "NO OVERTOME";
	}
	
}