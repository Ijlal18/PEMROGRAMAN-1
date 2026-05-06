package P3_IJLAL.src.tugas;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

public class tugas {
    public static void main(String[] args) {
     BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
     Locale Indonesia = new Locale("id", "ID");
        NumberFormat formaterRupiah = NumberFormat.getCurrencyInstance(Indonesia);

        try {
            System.out.println("=== Program Kasir Warung Sederhana ===");
            System.out.print("Masukkan jumlah pesanan (misal: 5): ");
            String inputJumlah = br.readLine();
            int jumlah = Integer.parseInt(inputJumlah);
            double hargaPerUnit = 12500.0;
            double totalHarga = jumlah * hargaPerUnit;
            System.out.println("-------------------------------------");
            System.out.println("Item: Nasi Goreng Spesial");
            System.out.println("Harga Satuan: " + formaterRupiah.format(hargaPerUnit));
            System.out.println("Jumlah Pesanan: " + jumlah);
            System.out.println("Total Bayar: " + formaterRupiah.format(totalHarga));
            System.out.println("-------------------------------------");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat membaca input.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Mohon masukkan angka yang valid untuk jumlah pesanan.");
        }
    }
    
}
