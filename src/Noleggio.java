import java.util.ArrayList;

public class Noleggio {
    private Persona titolare;
    private String nome;
    private String indirizzo;
    private ArrayList<Autobus> autobusList;

    public Noleggio(Persona titolare, String nome, String indirizzo) {
        this.titolare = titolare;
        this.nome = nome;
        this.indirizzo = indirizzo;
        autobusList = new ArrayList<>();
    }

    //getter e setter
    public Persona getTitolare() {
        return titolare;
    }

    public void setTitolare(Persona titolare) {
        this.titolare = titolare;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getIndirizzo() {
        return indirizzo;
    }

    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    public ArrayList<Autobus> getAutobusList() {
        return autobusList;
    }

    // Inserire autobus
        public void aggiungiAutobus(Autobus a) {
        if (!autobusList.contains(a)) {
            autobusList.add(a);
        }
    }

    //eliminare autobus
        public void rimuoviAutobus(Autobus a) {
        if (autobusList.contains(a)) {
            autobusList.remove(a);
        }
    }

    //Trovare	a	chi	e’	noleggiato	un	autobus	data	la	sua	targa
        public Persona TrovaNoleggiatario(int targa) {
        for (Autobus bus : autobusList) {
            if (bus.getTarga() == targa) { // se la targa corrisponde
                return bus.getAssegnatarioNoleggio(); // ritorna la persona che lo sta noleggiando
            }
        }
        return null; // se non trovato ritorna null
    }

    //Cambiare	il	noleggiatore	di	un	autobus	data	la	sua	targa
        public boolean cambiaNoleggiatore(int targa, Persona assegnatarioNoleggio) {
        for (Autobus a : autobusList) {
            if (a.getTarga() == targa) {
                a.cambioNoleggio(assegnatarioNoleggio);
                return true;   // Trovato e cambiato
            }
        }
        return false;  // Non trovato
    }

    //targa dell'autobus noleggiato più volte
        public int targaPiuNoleggiata() {
        if (autobusList.isEmpty()) return -1; // se è vuota restituisce -1

        Autobus autobusMax = autobusList.get(0); //prendo il primo autobus come riferimento

        for (Autobus a : autobusList) { //scorro lista

            if (a.getNumNoleggi() > autobusMax.getNumNoleggi()) {  //se trovo uno con più noleggi, lo salvo come autobusMax.
                autobusMax = a;
            }
        }
        return autobusMax.getTarga(); //restituisco la targa più noleggiata
    }

    // Trovare	la	collection	delle	targhe	degli	autobus
        public ArrayList<Integer> getTarghe() {
        ArrayList<Integer> targhe = new ArrayList<>();//creo una nuova lista
        for (Autobus a : autobusList) { //scorro tutti gli autobus
            targhe.add(a.getTarga()); //aggiungo la targa di ciascun autobus alla lista
        }
        return targhe; //restituisco lista
    }

    // Restituire	la	collection	di	autobus	ordinata	in	base	al	prezzo	di	noleggio
        public void ordinaAutobusPerPrezzoCrescente() {
        autobusList.sort(new OrdinaPrezzo());
    }

    //Trovare	il	numero	di	autobus	elettrici	sono	presenti	nel	noleggio
        public int numeroAutobusElettrici() {
        int count = 0;
        for (Autobus a : autobusList) {
            if (a instanceof AutobusElettrico) {
                count++;
            }
        }
        return count;
    }

    //Trovare	l’autobus	con	prezzo	di	noleggio	piu’	alto
        public Autobus autobusPrezzoMassimo() {
        if (autobusList.isEmpty()) {
            return null; // se non ci sono autobus
        }
        // ordina in ordine crescente usando classe comparator
        autobusList.sort(new OrdinaPrezzo());
        // l'ultimo elemento ha il prezzo massimo dato che è in ordine crescente
        return autobusList.get(autobusList.size() - 1);
    }

    //Trovare	tutti	gli	autobus	che	hanno	almeno	x	posti
        public ArrayList<Integer> autobusConXPosti(int x) {
        ArrayList<Integer> targhe = new ArrayList<>(); //creo lista
        for (Autobus a : autobusList) { //scorro lista
        if (a.getNumPosti() >= x) { // se ha almeno x posti aggiunge alla lista
            targhe.add(a.getTarga());
        }
    }
    return targhe; // restituisce lista di targhe
}





}