import java.util.Objects;

public class Autobus {
    private CasaProduttriceBus casaProduttrice;
    private String modello;
    private static int numeroAutobusCostruiti;
    private int targa;
    private Persona assegnatarioNoleggio;
    private int numNoleggi;
    private int prezzoNoleggio;
    private int numPosti;


    // costruttore
    public Autobus(CasaProduttriceBus casaProduttrice, String modello, int targa,
                   Persona assegnatarioNoleggio, int prezzoNoleggio, int numPosti) {
        this.casaProduttrice = casaProduttrice;
        this.modello = modello;
        numeroAutobusCostruiti++;
        this.targa = targa;
        this.assegnatarioNoleggio = assegnatarioNoleggio;
        this.numNoleggi = 0;
        this.prezzoNoleggio = prezzoNoleggio;
        this.numPosti = numPosti;
    }
//getter per tutte le variabili
    public CasaProduttriceBus getCasaProduttrice() {
        return casaProduttrice;
    }

    public String getModello() {
        return modello;
    }

    public static int getNumeroAutobusCostruiti() {
        return numeroAutobusCostruiti;
    }

        public int getTarga() {
        return targa;
    }

    public Persona getAssegnatarioNoleggio() {
        return assegnatarioNoleggio;
    }

     public int getNumNoleggi() {
        return numNoleggi;
    }

        public int getPrezzoNoleggio() {
        return prezzoNoleggio;
    }

        public int getNumPosti() {
        return numPosti;
    }

    // setter per tutte le variabili tranne targa e NumNoleggi

        public void setCasaProduttrice(CasaProduttriceBus casaProduttrice) {
        this.casaProduttrice = casaProduttrice;
    }

        public void setModello(String modello) {
        this.modello = modello;
    }

        public void setAssegnatarioNoleggio(Persona assegnatarioNoleggio) {
        this.assegnatarioNoleggio = assegnatarioNoleggio;
    }

        public void setPrezzoNoleggio(int prezzoNoleggio) {
        this.prezzoNoleggio = prezzoNoleggio;
    }

         public void setNumPosti(int numPosti) {
        this.numPosti = numPosti;
    }


    //aumentare prezzo
        public void aumentaPrezzo(int valore) {
        this.prezzoNoleggio += valore;
    }
    //diminuisci prezzo
        public void diminuisciPrezzo(int valore) {
        this.prezzoNoleggio -= valore;
    }


    // metodo per cambiare assegnatario e aggiornare il numero di noleggi
        public boolean cambioNoleggio(Persona nuovoAssegnatario) {
        // controllo se la nuova persona è nulla
        if (nuovoAssegnatario == null) {
            return false; // non è possibile cambiare assegnatario
        }

        // se è lo stesso assegnatario, non faccio nulla
        if (this.assegnatarioNoleggio != null && this.assegnatarioNoleggio.equals(nuovoAssegnatario)) {
            return false; // già assegnatario attuale
        }

        // cambio assegnatario e incremento il numero di noleggi
        this.assegnatarioNoleggio = nuovoAssegnatario;
        this.numNoleggi++;
        return true; // cambio effettuato con successo
    }

    private void incrementaNoleggi() {
        this.numNoleggi++;
    }


   // metodo	equals	che	dice che	due	autobus	sono	uguali	se	hanno	stesso	numero	di	posti
    @Override
    public boolean equals(Object o) {
        // se è lo stesso oggetto, sono uguali
        if (this == o) return true;
        // se l'oggetto non è autobus restituisce falso
        if (!(o instanceof Autobus)) return false;
        Autobus a = (Autobus) o;
        // due autobus sono uguali se hanno lo stesso numero di posti
        return this.numPosti == a.getNumPosti();

    }


    @Override
    public String toString() {
        return "Autobus{" +
                "casaProduttrice=" + casaProduttrice +
                ", modello='" + modello + '\'' +
                ", targa=" + targa +
                ", assegnatarioNoleggio=" + assegnatarioNoleggio +
                ", numNoleggi=" + numNoleggi +
                ", prezzoNoleggio=" + prezzoNoleggio +
                ", numPosti=" + numPosti +
                '}';
    }


}

