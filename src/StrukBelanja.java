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

        int subtotal1 = harga1 * jumlah1;

        System.out.println("Subtotal barang 1 : " + subtotal1);
    }
}
