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

        int subtotal1 = harga1 * jumlah1;
        int subtotal2 = harga2 * jumlah2;
        int subtotal3 = harga3 * jumlah3;
        int totalBelanja = subtotal1 + subtotal2 + subtotal3;
        int kembalian = uangDibayar - totalBelanja;

        System.out.println("Total belanja : " + totalBelanja);
        System.out.println("Uang dibayar  : " + uangDibayar);
        System.out.println("Kembalian     : " + kembalian);
    }
}
