import java.util.Scanner;
public class Kafe13 {
    public static void menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat Datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("=====MENU RESTO KAFE=====");
        System.out.println("1. Kopi Hitam - Rp.15.000");
        System.out.println("2. Cappucino - Rp.20.000");
        System.out.println("3. Latte - Rp.22.000");
        System.out.println("4. Teh Tarik - Rp12.000");
        System.out.println("5. Roti Bakar - Rp10.000");
        System.out.println("6. Mie Goreng - Rp18.000");
        System.out.println("=========================");
        System.out.println("Silahkan pilih menu yang anda inginkan."); 
    }
      public static int hitungTotalHarga13 (int pilihanMenu, int banyakItem) {
        int []hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        
        int hargaTotal = hargaItems[pilihanMenu-1] * banyakItem;
        return hargaTotal;
    }
    public static int hitungDiskon(int totalKeseluruhan, String kodePromo, boolean isMember) {
        int diskon = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            diskon = totalKeseluruhan * 50 / 100;

        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            diskon = totalKeseluruhan * 30 / 100;

        } else {
            System.out.println("Kode promo invalid!");
        }

        if (isMember == true) {
            diskon += totalKeseluruhan * 10 / 100;
        }
        return diskon;

    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       menu("Andi", true);
       boolean isMember = true;
       int totalKeseluruhan = 0;
       String pesanLain = "y";

       while (pesanLain.equalsIgnoreCase("y")) {
        System.out.print("Masukkan nomor menu yang ingin anda pesan: ");
        int pilihanMenu = sc.nextInt();

        if (pilihanMenu < 1 || pilihanMenu >6) {
            System.out.println("Menu tidak  tersedia, silahkan input ulang!");
            continue;
        }

        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = sc.nextInt();


        int subTotal = hitungTotalHarga13(pilihanMenu, banyakItem);
        totalKeseluruhan += subTotal;

        System.out.print("\nApakah Anda ingin memesan menu lain? (y/n): ");
        pesanLain = sc.next();
       }
       System.out.print("Masukkan kode promo: ");
       String kodePromo = sc.next();

       int totalDiskon = hitungDiskon(totalKeseluruhan, kodePromo, isMember);
       int totalBayar = totalKeseluruhan - totalDiskon;

       System.out.println("\nTotal harga: Rp" + totalKeseluruhan);
       System.out.println("Besar diskon: Rp" + totalDiskon);
       System.out.println("Total yang harus dibayar: Rp" + totalBayar);
       sc.close();
    }
}

    
    
