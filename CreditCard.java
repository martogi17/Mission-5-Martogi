// Turunan Payment untuk kartu kredit
public class CreditCard extends Payment {

    // Override method process
    @Override
    public void process(int nominal) {
        System.out.print("Menghubungi Bank... ");
        System.out.println("Memotong Kartu Kredit Rp " + nominal + "... Suksess!");
    }
}