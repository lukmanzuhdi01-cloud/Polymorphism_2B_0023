public class Makanan extends Produk {

    private String Expired;

    public Makanan(String Nama, double Harga, int Stock, String Expired) {
        super(Nama, Harga, Stock);
        this.Expired = Expired;
    }
    @Override
    public double hitungTotalBayar(int jumlah){
        return hitungTotalHarga(jumlah) * 0.5;
    }
    @Override
    public void tampilInfo(){
        super.tampilInfo();
        System.out.println("Expired:     "+ Expired);
    }

    
}