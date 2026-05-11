public class Kasir {
    private String namaKasir;

    public Kasir(String namaKasir){
        this.namaKasir = namaKasir;
    }

    public void transaksi(Produk p, int jumlah){
        double hargaAkhir = 0.0;
        
        if (jumlah > p.getStock()) {
            System.out.println("out of stock");
        }else{
            hargaAkhir = p.hitungTotalBayar(jumlah);
            p.setStock(jumlah);
        }
        //Syarat polymorpysm
        System.out.println("===========Sinar Jaya==============");
        System.out.println("namaKasir:"+ namaKasir);
        System.out.println("jumlahBeli:"+ jumlah);
        System.out.println("total harga:"+ hargaAkhir);
        System.out.println("sisa stok:"+ p.getStock());
    }
        

}
    