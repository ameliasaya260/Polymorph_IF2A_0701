public class Kasir {
    private String namaKasir;

    public Kasir(String namaKasir) {
        this.namaKasir = namaKasir;
    }

    public void tampilIdentitas() {
        System.out.println("======TOKO GARUDA======" );
        System.out.println("Nama Kasir: " + namaKasir);
    
    }

    public void prosesBelanja(Produk p, int jmlhBeli) {
       
       if (p.getStok() <= jmlhBeli) {
        System.out.println("Out of stock");
         } 
         {
        double hargaAkhir = p.hitungHargaAkhir(jmlhBeli);
        System.out.println("harga Akhir: " + hargaAkhir);
        p.setStok(p.getStok() - jmlhBeli);

         }
         System.out.println("Stok terbaru: " + p.getStok());
    }
}