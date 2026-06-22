public class AutobusElettrico extends Autobus{
    protected int autonomia;
    protected int tempoRicarica;

    public AutobusElettrico(CasaProduttriceBus casaProduttrice, String modello, int targa,
                            Persona assegnatarioNoleggio, int prezzoNoleggio, int numPosti, int autonomia, int tempoRicarica){
        super(casaProduttrice, modello, targa, assegnatarioNoleggio, prezzoNoleggio, numPosti);
    this.autonomia = autonomia;
    this.tempoRicarica = tempoRicarica;
    }

    public int getAutonomia() {
        return autonomia;
    }

    public int getTempoRicarica() {
        return tempoRicarica;
    }
// metodo per aumentare l'autonomia
    public void aumentaAutonomia(int valore) {this.autonomia += valore;}

    @Override
    public String toString() {
        return "AutobusElettrico{" +
                "autonomia=" + autonomia +
                ", tempoRicarica=" + tempoRicarica +
                '}';
    }
}
