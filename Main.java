import java.util.Scanner;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));
            
            // Daftar Menu
            Menu[] daftarMenu = {
                new Menu("Nasi Goreng", 25000, "Makanan"),
                new Menu("Ayam Bakar", 30000, "Makanan"),
                new Menu("Nasi Kuning", 25000, "Makanan"),
                new Menu("Mie Goreng", 20000, "Makanan"),
                new Menu("Es Teh", 8000, "Minuman"),
                new Menu("Jus Jeruk", 8000, "Minuman"),
                new Menu("Cappucino Dingin", 8000, "Minuman"),
                new Menu("Jus Alpukat", 15000, "Minuman")
            };
            
            // Tampilkan Menu
            System.out.println("=== MENU RESTORAN ===");
            for (int i = 0; i < daftarMenu.length; i++) {
                System.out.println((i + 1) + ". " +
                        daftarMenu[i].getNama() +
                        " - Rp " + nf.format(daftarMenu[i].getHarga()));
            }
            
            // Keranjang
            ArrayList<Integer> pilihan = new ArrayList<>();
            ArrayList<Integer> jumlah = new ArrayList<>();
            
            System.out.println("\nMasukkan pesanan (maksimal 4 item, 0 untuk selesai)");
            
            for (int i = 0; i < 4; i++) {
                System.out.print("Pilih menu ke-" + (i + 1) + ": ");
                int pilih = scanner.nextInt();
                
                if (pilih == 0) break;
                
                if (pilih < 1 || pilih > daftarMenu.length) {
                    System.out.println("Menu tidak valid!");
                    i--;
                    continue;
                }
                
                System.out.print("Jumlah: ");
                int qty = scanner.nextInt();
                
                if (qty <= 0) {
                    System.out.println("Jumlah tidak valid!");
                    i--;
                    continue;
                }
                
                pilihan.add(pilih - 1);
                jumlah.add(qty);
            }
            
            // Perhitungan
            double subtotal = 0;
            boolean adaMinuman = false;
            double hargaMinumanBOGO = 0;
            
            for (int i = 0; i < pilihan.size(); i++) {
                Menu m = daftarMenu[pilihan.get(i)];
                int qty = jumlah.get(i);
                
                subtotal += m.getHarga() * qty;
                
                if (m.getKategori().equalsIgnoreCase("Minuman") && !adaMinuman) {
                    adaMinuman = true;
                    hargaMinumanBOGO = m.getHarga();
                }
            }
            
            double diskon = (subtotal > 100000) ? subtotal * 0.10 : 0;
            double bogo = (subtotal > 50000 && adaMinuman) ? hargaMinumanBOGO : 0;
            
            double subtotalSetelahPromo = subtotal - diskon - bogo;
            double pajak = subtotalSetelahPromo * 0.10;
            double biayaPelayanan = 20000;
            double totalAkhir = subtotalSetelahPromo + pajak + biayaPelayanan;
            
            // Struk
            System.out.println("\n==== STRUK PEMBAYARAN ====");
            
            for (int i = 0; i < pilihan.size(); i++) {
                Menu m = daftarMenu[pilihan.get(i)];
                int qty = jumlah.get(i);
                double totalItem = m.getHarga() * qty;
                
                System.out.println(m.getNama() + " x" + qty +
                        " = Rp " + nf.format(totalItem));
            }
            
            System.out.println("--------------------------------------");
            System.out.println("Subtotal              : Rp " + nf.format(subtotal));
            
            if (diskon > 0)
                System.out.println("Diskon 10%            : -Rp " + nf.format(diskon));
            
            if (bogo > 0)
                System.out.println("Promo BOGO Minuman    : -Rp " + nf.format(bogo));
            
            System.out.println("Subtotal setelah promo: Rp " + nf.format(subtotalSetelahPromo));
            System.out.println("Pajak 10%             : Rp " + nf.format(pajak));
            System.out.println("Biaya pelayanan       : Rp " + nf.format(biayaPelayanan));
            System.out.println("TOTAL BAYAR           : Rp " + nf.format(totalAkhir));
            System.out.println("==== TERIMA KASIH ====");
        }
    }
}
