public class CasaProduttriceBus {
    private String nome;
    private Persona titolare;
    private String nazione;

    public CasaProduttriceBus(String nome, Persona Titolare, String Nazione) {
        this.nome = nome;
        this.titolare = titolare;
        this.nazione = nazione;
    }
    //getter
    public String getNome() {
        return nome;
    }

    public Persona getTitolare() {
        return titolare;
    }

    public String getNazione() {
        return nazione;
    }
    //setter
    public void setTitolare(Persona titolare) {
        titolare = titolare;
    }

    @Override
    public String toString() {
        return "CasaProduttriceBus{" +
                "nome='" + nome + '\'' +
                ", Titolare=" + titolare +
                ", Nazione='" + nazione + '\'' +
                '}';
    }
}