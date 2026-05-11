public abstract class Produk {
    String  Nama;
    double Harga;
    private int Stock;
    
    public Produk(String Nama, double Harga, int Stock){
        this.Nama = Nama;
        this.Harga = Harga;
        this.Stock = Stock;
    }
    public int getStock(){
        return Stock;
    }
    
    public void setStock(int jumlah){
        Stock -= jumlah;
    }

    public void tampilInfo(){
        System.out.println("Nama:    "+ Nama);
        System.out.println("Harga:   "+ Harga);
        System.out.println("Stock :  "+ Stock);
    }

    public double hitungTotalHarga(int jumlah){
        return jumlah * Harga;
    }
    public abstract double hitungTotalBayar(int jumlah);









}