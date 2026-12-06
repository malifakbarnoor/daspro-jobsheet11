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
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       menu ("Andi",true );

    }
}