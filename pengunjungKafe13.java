static void daftarPengunjung (String... namaPengunjung) {
    System.out.println("Daftar Nama Pengunjung: ");
    for (String nama: namaPengunjung){
        System.out.println("- " + nama);
    }
}

public static int hitungTotalBelanja (int...harga) {
    int total = 0;
    for (int i = 0; i < harga.length; i++) {
        total += harga[i];
    }
    return total;
}

public static void main (String[] args) {
    daftarPengunjung("Andi");
     System.out.println(hitungTotalBelanja(10000));
     System.out.println(hitungTotalBelanja(10000, 15000, 25000));
     System.out.println(hitungTotalBelanja(10000, 15000, 30000, 5000, 25000));

}
