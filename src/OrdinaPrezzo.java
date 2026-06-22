import java.util.Comparator;

public class OrdinaPrezzo implements Comparator<Autobus> {

    @Override
    public int compare(Autobus a1, Autobus a2) {
        int prezzo1 = a1.getPrezzoNoleggio();
        int prezzo2 = a2.getPrezzoNoleggio();

        if (prezzo1 < prezzo2) return -1;
        else if (prezzo1 > prezzo2) return 1;
        return 0; //
    }
}
