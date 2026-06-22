public class AutobusSpeciale extends Autobus {

    public AutobusSpeciale(CasaProduttriceBus casaProduttrice, String modello, int targa,
                           Persona assegnatarioNoleggio, int prezzoNoleggio, int numPosti) {
        super(casaProduttrice, modello, targa, assegnatarioNoleggio, prezzoNoleggio, numPosti);
    }

    // Overriding del metodo per noleggiare che richiede la patente D
    @Override
    public boolean cambioNoleggio(Persona nuovoAssegnatario) {
        if (nuovoAssegnatario == null) {
            System.out.println("Errore: il nuovo assegnatario non può essere null.");
            return false;
        }

        if (nuovoAssegnatario.getTipoPatente() != 'D') {
            System.out.println("Errore: per noleggiare un autobus speciale serve la patente D.");
            return false;
        }

        // Esegue il cambio tramite la superclasse
        boolean risultato = super.cambioNoleggio(nuovoAssegnatario);

        if (risultato) {
            System.out.println("Noleggio dell'autobus speciale eseguito con successo da "
                    + nuovoAssegnatario.getCognome());
        }

        return risultato;
    }


    @Override
    public String toString() {
        return "AutobusSpeciale{}";
    }
}


