public class Persona {
    protected String cognome;
    protected String indirizzo;
    private int id;
    private static int idCounter = 0;
    private char tipoPatente;

    public Persona(String cognome, String indirizzo, char tipoPatente) {
        this.cognome = cognome;
        this.indirizzo = indirizzo;
        this.id = idCounter++;
        this.tipoPatente = tipoPatente;
    }

    //getter

    public String getCognome() {
        return cognome;
    }

    public String getIndirizzo() {
        return indirizzo;
    }

    public int getId() {
        return id;
    }

    public char getTipoPatente() {return tipoPatente;}
    // setter
    public void setIndirizzo(String indirizzo) { this.indirizzo = indirizzo;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "cognome='" + cognome + '\'' +
                ", indirizzo='" + indirizzo + '\'' +
                ", id=" + id +
                ", tipoPatente=" + tipoPatente +
                '}';
    }
}


