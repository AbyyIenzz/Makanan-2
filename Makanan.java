import java.util.Scanner;

public class Makanan {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            String[] daftarMenu = {
                "Burger",
                "Pizza",
                "Fried Chicken",
                "Pasta Carbonara"
            };
            int[] hargaMenu = {75000, 100000, 60000, 85000};

            System.out.println("=== SELAMAT DATANG DI KASIR RESTORAN CEPAT SAJI ===");
            System.out.println("Daftar Menu Hari Ini:");
            for (int i = 0; i < daftarMenu.length; i++) {
                System.out.println((i + 1) + ". " + daftarMenu[i] + " - Rp" +  hargaMenu[i]);
            }

            System.out.print("\nPilih nomor menu yang ingin dipesan: ");
            int nomorMenu = sc.nextInt();
            sc.nextLine(); // konsumsi newline

            System.out.print("Masukkan jumlah porsi: ");
            int jumlahPorsi = sc.nextInt();
            sc.nextLine();

            System.out.print("Masukkan nama pemesan: ");
            String namaPemesan = sc.nextLine();

            System.out.print("Pilih metode pembayaran (Cash / E-Wallet / Debit): ");
            String metodePembayaran = sc.nextLine();

            int subtotal = hargaMenu[nomorMenu - 1] * jumlahPorsi;
            double diskon = 0;
            if (subtotal >= 150000) {
                diskon = subtotal * 0.15;
            } else if (subtotal >= 75000) {
                diskon = subtotal * 0.08;
            }
            double totalBayar = subtotal - diskon;

            System.out.println("\n===== STRUK PEMESANAN MAKANAN =====");
            System.out.println("Nama Pemesan    : " + namaPemesan);
            System.out.println("Menu Dipesan    : " + daftarMenu[nomorMenu - 1]);
            System.out.println("Jumlah Porsi    : " + jumlahPorsi);
            System.out.println("Harga per Porsi : Rp" + hargaMenu[nomorMenu - 1]);
            System.out.println("Subtotal        : Rp" + subtotal);
            if (diskon > 0) {
                System.out.println("Diskon          : Rp" + (int)diskon);
            }
            System.out.println("Total Bayar     : Rp" + (int)totalBayar);
            System.out.println("Metode Pembayaran: " + metodePembayaran);
            System.out.println("==========================================");
            System.out.println("Terima kasih sudah memesan di Restoran Cepat Saji!");
            System.out.println("Selamat menikmati hidangan Anda, pelanggan spesial!");
        }
    }
}
