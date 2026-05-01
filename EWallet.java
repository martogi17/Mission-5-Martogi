// Turunan Payment untuk E-Wallet
public class EWallet extends Payment {

    @Override
    public void process(int nominal) {
        String hasil = "Memotong saldo E-Wallet sebesar Rp " + nominal + "... Suksess!";
        System.out.println(hasil);
    }

    // Method tambahan
    public void inputPin() {
        System.out.print("Memasukkan ");
        System.out.println("6 digit PIN E-Wallet...");
    }
}