import java.util.Scanner;
public class HitungBalok13 {
   public static void main(String[] args) {
       // Balok 1
    System.out.println("Luas Permukaan Balok 1: " + hitungLuasPermukaanBalok(4, 3, 5));
    System.out.println("Volume Balok 1: " + hitungVolume(5, 4, 3));

    // Balok 2
    System.out.println("Luas Permukaan Balok 2: " + hitungLuasPermukaanBalok(6, 4, 2));
    System.out.println("Volume Balok 2: " + hitungVolume(2, 6, 4));

    // Balok 3
    System.out.println("Luas Permukaan Balok 3: " + hitungLuasPermukaanBalok(10, 5, 3));
    System.out.println("Volume Balok 3: " + hitungVolume(3, 10, 5));
   }
    public static int hitungLuasPermukaanBalok(int p, int l, int t) {
    int luasPermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    return luasPermukaan;
    }
   

    public static int hitungLuas(int pjg, int lb) {
       int Luas = pjg * lb;
       return Luas;

    }

    public static int hitungVolume(int tinggi, int a, int b) {
        int Volume = (a * b) * tinggi;
        return Volume;
    }
   
}
