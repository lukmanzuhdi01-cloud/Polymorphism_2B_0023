public class Main {
    


    public static void main(String[] args) {
    Produk p = new Makanan("Wagyu", 20000, 10, "3 days");
    Produk p2 = new Elektronik("Ipad", 80000, 15, 5, "Apple");
    Kasir k = new Kasir("Ferry");
    
    p.tampilInfo();
    k.transaksi(p, 10);

    System.out.println("");
    System.out.println("");
    p2.tampilInfo();
    k.transaksi(p2, 10);
    }
}
