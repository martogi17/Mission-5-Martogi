// Program utama
public class MainGateway {

    public static void main(String[] args) {

        //!Array berisi berbagai metode pembayaran (polymorphism)
        Payment[] list = { new EWallet(), new CreditCard() };

        for (Payment item : list) {

            //!Memanggil method sesuai tipe objek
            item.process(100000);

            //!Cek apakah objek EWallet
            if (item instanceof EWallet) {
                //!Downcasting
                ((EWallet) item).inputPin();
            }
        }
    }
}