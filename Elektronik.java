public class Elektronik extends Produk {

    int garansi;
    String merk;


    public Elektronik(String Nama, double Harga, int Stock, int garansi, String merk) {
        super(Nama, Harga, Stock);
        this.garansi = garansi;
        this.merk = merk;
    }
    @Override
    public double hitungTotalBayar(int jumlah){
        return hitungTotalHarga(jumlah) * 0.85;
    }

    @Override
    public void tampilInfo(){
        super.tampilInfo();
        System.out.println("garansi:"+ garansi);
        System.out.println("merk:"+ merk);
    }

}
