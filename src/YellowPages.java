import java.util.ArrayList;
import java.util.HashMap;


    public class YellowPages {
    private HashMap<String, Noleggio> citta;
    private ArrayList<Persona> personeIscritte;

    public YellowPages() {
        citta = new HashMap<>();
        personeIscritte = new ArrayList<>();
    }

    public HashMap<String, Noleggio> getCitta() {
        return citta;
    }

    public void setCitta(HashMap<String, Noleggio> citta) {
        this.citta = citta;
    }

    public ArrayList<Persona> getPersoneIscritte() {
        return personeIscritte;
    }

    public void setPersoneIscritte(ArrayList<Persona> personeIscritte) {
        this.personeIscritte = personeIscritte;
    }

  //aggiungere	una	città	e	il	suo	noleggio	(con	errore	se	la	città	già	esiste)
    public boolean aggiungiCitta(String nomeCitta, Noleggio noleggio) {
        if (citta.containsKey(nomeCitta)) {
            return false; // città già presente
        } else {
            citta.put(nomeCitta, noleggio);
            return true;  // aggiunta avvenuta
        }
    }

    //eliminare	una	coppia	città-noleggio
        public boolean rimuoviCitta(String nomeCitta) {
        if (citta.containsKey(nomeCitta)) {
            citta.remove(nomeCitta);
            return true;   // rimozione eseguita
        } else {
            return false;  // città non trovata
        }
    }


    //aggiungere persona
        public void aggiungiPersona(Persona p) {
        if (!personeIscritte.contains(p)) {
            personeIscritte.add(p);
        }
    }

    //eliminare una persona
        public void rimuoviPersona(Persona p) {
        if (personeIscritte.contains(p)) {
            personeIscritte.remove(p);
        }
    }

    //dato	il	nome	di	una	città,	restituire	la	collection	di	targhe	di	bus	disponibili	in	quella	citta
        public boolean targheAutobusInCitta(String nomeCitta, ArrayList<Integer> listaTarghe) {
        if (!citta.containsKey(nomeCitta)) {
            return false; // città non trovata
        }

        Noleggio noleggio = citta.get(nomeCitta);
        listaTarghe.addAll(noleggio.getTarghe());
        return true; // città trovata e targhe aggiunte
    }

    //data	la	targa	di	un	autobus,	trovare	in	quale	citta’	e’	noleggiabile
        public String trovaCittaPerTarga(int targa) {
        for (String nomeCitta : citta.keySet()) {  // scorro tutte le città
            Noleggio noleggio = citta.get(nomeCitta);   // prendo il noleggio associato quella città
            if (noleggio.getTarghe().contains(targa)) { // richiamo il metodo getTarga della classe Noleggio e uso contains per verificare se la lista di targhe contiene quella targa
                return nomeCitta;  // restituisco il nome della città
            }
        }
        return null; // se non trovato
    }

    //ordina per cognome
        public void ordinaPersonePerCognome() {
        ComparatorePerCognome comparatore = new ComparatorePerCognome();
        personeIscritte.sort(comparatore);
    }

    //contare il numero di persone iscritte
        public int numeroPersoneIscritte() {
        return personeIscritte.size();
    }

    //elenco delle città in cui abbiamo un noleggio, keyset restituisce tutte le chiavi della mappa, se c'è la chiave=abbiamo valore
        public ArrayList<String> elencoCittaConNoleggio() {
        return new ArrayList<>(citta.keySet());
    }












}
