public class Elektronik extends Produk {
    private int garansi;

    public Elektronik(String nama, double harga, int stok, int garansi) {
        super(nama, harga, stok);
        this.garansi = garansi;
    }

    @Override
    public double hitungHargaAkhir(int jmlhBeli) {
        System.out.println("Total harga: " + hitungTotalHarga(jmlhBeli));
        return hitungTotalHarga(jmlhBeli) * 0.85;
    }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Garansi: " + garansi + " Tahun");
    }

    
}
