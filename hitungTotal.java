public static int hitungTotalBelanja (int...harga) {
    int total = 0;
    for (int i = 0; i < harga.length; i++) {
        total += harga[i];
    }
    return total;
}
public static void main (String[] args) {
    int total = hitungTotalBelanja(15000);
    System.out.println("Total yang harus dibayar " + harga.length + " Barang: "+ (total));

   
}
