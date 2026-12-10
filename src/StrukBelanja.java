import java.util.Scanner;

public class StrukBelanja {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Nama barang 1   : ");
        String nama1 = in.nextLine();
        System.out.print("Harga satuan    : ");
        int harga1 = in.nextInt();
        System.out.print("Jumlah          : ");
        int jumlah1 = in.nextInt();
        in.nextLine();   // buang sisa baris setelah angka, supaya nama berikutnya terbaca utuh

        System.out.print("Nama barang 2   : ");
        String nama2 = in.nextLine();
        System.out.print("Harga satuan    : ");
        int harga2 = in.nextInt();
        System.out.print("Jumlah          : ");
        int jumlah2 = in.nextInt();
        in.nextLine();

        System.out.print("Nama barang 3   : ");
        String nama3 = in.nextLine();
        System.out.print("Harga satuan    : ");
        int harga3 = in.nextInt();
        System.out.print("Jumlah          : ");
        int jumlah3 = in.nextInt();

        System.out.print("Uang dibayar    : ");
        int uangDibayar = in.nextInt();

        // Semua hasil hitungan disimpan di variabel dulu, baru ditampilkan
        int subtotal1 = harga1 * jumlah1;
        int subtotal2 = harga2 * jumlah2;
        int subtotal3 = harga3 * jumlah3;
        int totalBelanja = subtotal1 + subtotal2 + subtotal3;
        int kembalian = uangDibayar - totalBelanja;

        System.out.println();
        System.out.println("===== STRUK BELANJA =====");
        System.out.printf("%-13s%d x %d  = %5d%n", nama1, jumlah1, harga1, subtotal1);
        System.out.printf("%-13s%d x %d  = %5d%n", nama2, jumlah2, harga2, subtotal2);
        System.out.printf("%-13s%d x %d  = %5d%n", nama3, jumlah3, harga3, subtotal3);
        System.out.println("-------------------------");
        System.out.printf("%-23s= %5d%n", "Total belanja", totalBelanja);
        System.out.printf("%-23s= %5d%n", "Uang dibayar", uangDibayar);
        System.out.printf("%-23s= %5d%n", "Kembalian", kembalian);
    }
}
