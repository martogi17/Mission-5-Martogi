// Class induk untuk semua jenis pembayaran
public class Payment {

    // Method dasar
    public void process(int nominal) {
        System.out.println("Memproses pembayaran umum: Rp " + nominal);
    }

    // OVERLOADING dengan tambahan kode promo
    public void process(int nominal, String promo) {
        System.out.println(
            "Memproses pembayaran: Rp " + nominal + " dengan diskon kode " + promo
        );
    }
}