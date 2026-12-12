import java.util.Scanner;
public class TabungKerucut13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;
        do {
            System.out.println("\n=== MENU PERHITUNGAN ===");
            System.out.println("0. Keluar");
            System.out.println("1. Hitung Luas Lingkaran");
            System.out.println("2. Hitung Volume Tabung");
            System.out.println("3. Hitung Luas Permukaan Tabung");
            System.out.println("4. Hitung Volume Kerucut");
            System.out.print("Pilih menu (0 - 4): ");
            pilihan = input.nextInt();
            System.out.println();
            
            if (pilihan == 1) {
                System.out.print("Masukkan jari-jari (r): ");
                double r = input.nextDouble();
                double hasilLuasLingkaran = luasLingkaran(r);
                System.out.println("Hasil Luas Lingkaran: " + hasilLuasLingkaran);

            } else if (pilihan == 2) {
                System.out.print("Masukkan jari-jari (r): ");
                double r = input.nextDouble();
                System.out.print("Masukkan tinggi (t): ");
                double t = input.nextDouble();
                double hasilVolumeTabung = volumeTabung(r, t);
                System.out.println("Hasil Volume Tabung: " + hasilVolumeTabung);

            } else if (pilihan == 3) {
                System.out.print("Masukkan jari-jari (r): ");
                double r = input.nextDouble();
                System.out.print("Masukkan tinggi (t): ");
                double t = input.nextDouble();
                double hasilLuasTabung = luasPermukaanTabung(r, t);
                System.out.println("Hasil Luas Permukaan Tabung: " + hasilLuasTabung);

            } else if (pilihan == 4) {
                System.out.print("Masukkan jari-jari (r): ");
                double r = input.nextDouble();
                System.out.print("Masukkan tinggi (t): ");
                double t = input.nextDouble();
                double hasilVolumeKerucut = volumeKerucut(r, t);
                System.out.println("Hasil Luas Permukaan Tabung: " + hasilVolumeKerucut);

            } else if (pilihan == 0) {
                System.out.println("Program selesai. Terima kasih!");

            } else {
                System.out.println("Pilihan tidak valid, silakan coba lagi.");
            }

        } while (pilihan != 0);
        input.close();
    }

    static double luasLingkaran(double r) {
        double luasLkr = 3.14 * r * r;
        return luasLkr;
    }
    static double volumeTabung (double r, double tinggi) {
        double volumeTbng = luasLingkaran(r) * tinggi;
        return volumeTbng;
    }
    static double luasPermukaanTabung (double r, double t) {
        double luasTbng = 2 * 3.14 * r * (r * t);
        return luasTbng;
    }
    static double volumeKerucut (double r, double t) {
        double volumeKrct = luasPermukaanTabung(r, t) / 3;
        return volumeKrct;
    }
}
