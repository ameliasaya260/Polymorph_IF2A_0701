public class Main {
    public static void main(String[] args) {
       Produk p1 = new Elektronik("Samsung", 1000000, 5, 2);
       Produk p2 = new Makanan("Bakso", 1000, 100, 3);
       Kasir kasir = new Kasir("maman");

       p1.tampilinfo();
       kasir.tampilIdentitas();
       kasir.prosesBelanja(p1, 3);

       System.out.println();
       System.out.println();
       p2.tampilinfo();
         kasir.tampilIdentitas();
         kasir.prosesBelanja(p2, 11);
    }
}