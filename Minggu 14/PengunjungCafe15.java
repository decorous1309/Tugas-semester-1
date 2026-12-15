public class PengunjungCafe15 {
    public static void main(String[] args) {
        daftarPengujung("Ali", "Budi", "Citra");
        daftarPengujung("Andi");
        daftarPengujung("Doni", "Eti", "Fahmi", "Galih");

    }
    static void daftarPengujung(String... namaPengunjung) {
    System.out.println("Daftar Nama Pengunjung:");
        for (int i = 0; i < namaPengunjung.length; i++) {
        System.out.println("- " + namaPengunjung[i]);
        }
    }


}