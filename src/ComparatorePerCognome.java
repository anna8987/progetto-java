import java.util.Comparator;

public class ComparatorePerCognome implements Comparator<Persona> {

    @Override
    public int compare(Persona p1, Persona p2) {
        return p1.getCognome().compareTo(p2.getCognome());
    }
}