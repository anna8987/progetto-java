import java.util.ArrayList;

public class TestPrimoAssignment {
    public static void main(String[] args) {

        // PRIMO ASSIGMENT
        System.out.println("PRIMO ASSIGMENT");
        // Creo alcune persone
        Persona P1 = new Persona("Pippo", "Roma", 'A');
        Persona P2 = new Persona("Pluto", "Firenze", 'D');
        Persona P3 = new Persona("Paperino", "Verona", 'D');
        System.out.println(P1.toString());
        System.out.println(P2.toString());

        // Creo una casa produttrice
        CasaProduttriceBus iveco = new CasaProduttriceBus("IVECO", P1, "Italia");
        System.out.println(iveco.toString());

        // Creo alcuni autobus
        Autobus bus1 = new Autobus(iveco, "Urban", 126, P1, 500, 8);
        Autobus bus2 = new Autobus(iveco, "Cross", 399, P2, 800, 10);
        Autobus bus3 = new Autobus(iveco, "Classic", 488, P3, 200, 10);
        System.out.println(bus1.toString());
        System.out.println(bus2.toString());

        // Mostro il numero totale di autobus costruiti
        System.out.println("Autobus costruiti: " + Autobus.getNumeroAutobusCostruiti());

        // Stampo le informazioni principali
        System.out.println("Bus 1 assegnato a: " + bus1.getAssegnatarioNoleggio().getCognome());
        System.out.println("Numero noleggi: " + bus1.getNumNoleggi());
        System.out.println("Prezzo: " + bus1.getPrezzoNoleggio() + " €");

        // cambio assegnatario
        // Assegno inizialmente P1
        bus1.cambioNoleggio(P1);
        System.out.println("Assegnatario iniziale: " + bus1.getAssegnatarioNoleggio().getCognome());
        System.out.println("Numero noleggi: " + bus1.getNumNoleggi());

        // Cambio assegnatario a P2
        boolean cambiato1 = bus1.cambioNoleggio(P2);
        if (cambiato1) {
            System.out.println("Cambio assegnatario avvenuto con successo.");
        } else {
            System.out.println("Cambio assegnatario non effettuato.");
        }
        System.out.println("Nuovo assegnatario: " + bus1.getAssegnatarioNoleggio().getCognome());
        System.out.println("Numero noleggi aggiornato: " + bus1.getNumNoleggi());


        // Aumento il prezzo del noleggio
        bus1.aumentaPrezzo(100);
        System.out.println("Prezzo aumentato: " + bus1.getPrezzoNoleggio() + " €");

        // Diminuisco il prezzo del noleggio
        bus1.diminuisciPrezzo(200);
        System.out.println("Prezzo diminuito: " + bus1.getPrezzoNoleggio() + " €");


        //SECONDO ASSIGMENT

        System.out.println("SECONDO ASSIGMENT");
        // equals
        System.out.println(bus1.equals(bus2)); //restituirà false perchè il numero posti è diverso 8-10
        System.out.println(bus2.equals(bus3)); //restituirà true perchè il numero posti è uguale 10-10

        // Metodo	per	aumentare	autonomia
        AutobusElettrico busE = new AutobusElettrico(iveco, "EcoCity", 229, P2, 1200, 15, 250, 6);
        System.out.println(busE);

        busE.aumentaAutonomia(50); // aumento autonomia
        System.out.println("Autonomia aumentata: " + busE.getAutonomia() + "km");

        // patente D
        AutobusSpeciale Special1 = new AutobusSpeciale(iveco, "Special", 566, P2, 1000, 12);
        System.out.println(Special1.toString());

        // noleggio con patente non valida
        boolean cambiato2 = Special1.cambioNoleggio(P1);// patente A → errore
        // noleggio con patente valida
        boolean cambiato3 = Special1.cambioNoleggio(P3);// patente D → ok



        // TERZO ASSIGMENT
        System.out.println("TERZO ASSIGMENT");
        System.out.println("noleggio");
        //creo la classe noleggio
        Noleggio noleggio = new Noleggio(P1, "AutobusService", "Via Roma 10");

        //aggiungo autobus arraylist
        noleggio.aggiungiAutobus(bus1);
        noleggio.aggiungiAutobus(bus2);
        noleggio.aggiungiAutobus(bus3);
        noleggio.aggiungiAutobus(busE);
        noleggio.aggiungiAutobus(Special1);
        //targhe dopo l'aggiunta
        System.out.println("Targhe dopo aggiunta: " + noleggio.getTarghe());


       //Rimuovo bus2 dal noleggio
        noleggio.rimuoviAutobus(bus2);
        //Controllo lista targhe dopo la rimozione
        System.out.println("Targhe dopo rimozione: " + noleggio.getTarghe());


        //a	chi	e’	noleggiato	un	autobus	data	la	sua	targa
        Persona titolareBus1 = noleggio.TrovaNoleggiatario(229);
        if (titolareBus1 != null) {
            System.out.println("Autobus noleggiato da: " + titolareBus1.getCognome());
        }

        //Cambiare	il	noleggiatore	di	un	autobus	data	la	sua	targa
        boolean cambiato = noleggio.cambiaNoleggiatore(566, P3);

        if (cambiato) {
            System.out.println("Cambio noleggiatore avvenuto con successo.");
        } else {
            System.out.println("Autobus non trovato.");
        }

        // Trovo la targa dell'autobus più noleggiato
        int targaPiuNoleggiata = noleggio.targaPiuNoleggiata();
        System.out.println("L'autobus più noleggiato ha la targa: " + targaPiuNoleggiata);


        // Trovo la collection delle targhe
        ArrayList<Integer> targheAutobus = noleggio.getTarghe();
        // Stampo le targhe
        System.out.println("Targhe degli autobus presenti nel noleggio:");
        for (int targa : targheAutobus) {
            System.out.println(targa);
        }


        //collection di autobus ordinata in base al prezzo di noleggio
        noleggio.ordinaAutobusPerPrezzoCrescente();
        // Stampo gli autobus ordinati per prezzo
        System.out.println("Autobus ordinati per prezzo crescente:");
        for (Autobus a : noleggio.getAutobusList()) {
            System.out.println("Targa: " + a.getTarga() + ", Prezzo: " + a.getPrezzoNoleggio());
        }


        // Trovo il numero di autobus elettrici presenti
        int numeroElettrici = noleggio.numeroAutobusElettrici();
        System.out.println("Numero di autobus elettrici presenti nel noleggio: " + numeroElettrici);


        //Trovare	l’autobus	con	prezzo	di	noleggio	piu’	alto
        Autobus busMax = noleggio.autobusPrezzoMassimo();
        if (busMax != null) {
            System.out.println("Autobus con prezzo più alto:");
            System.out.println("Targa: " + busMax.getTarga() +
                    ", Prezzo: " + busMax.getPrezzoNoleggio() +
                    ", Modello: " + busMax.getModello());
        } else {
            System.out.println("Non ci sono autobus nel noleggio.");
        }


        // Trovo tutti gli autobus con almeno 10 posti
        int postiMinimi = 10;
        ArrayList<Integer> XPosti= noleggio.autobusConXPosti(postiMinimi);
        System.out.println("Autobus con almeno " + postiMinimi + " posti:");
        for (int targa : XPosti) {
            System.out.println("Targa: " + targa);


            System.out.println("yellowpages");
            YellowPages yp = new YellowPages(); // creo un'istanza
            yp.aggiungiCitta("Roma", noleggio); // uso l'istanza per chiamare il metodo

            Noleggio noleggioFirenze = new Noleggio(P2, "AutobusService Firenze", "Via Firenze 20");
            noleggioFirenze.aggiungiAutobus(bus3);

            Noleggio noleggioMilano= new Noleggio(P3, "AutobusService Milano", "Via Milano");


            // aggiungo le città con i noleggi
            if (yp.aggiungiCitta("Roma", noleggio)) {
                System.out.println("Città Roma aggiunta correttamente.");
            } else {
                System.out.println("Errore: la città Roma è già presente.");
            }

            if (yp.aggiungiCitta("Firenze", noleggioFirenze)) {
                System.out.println("Città Firenze aggiunta correttamente.");
            } else {
                System.out.println("Errore: la città Firenze è già presente.");
            }

            if (yp.aggiungiCitta("Milano", noleggioMilano)) {
                System.out.println("Città Milano aggiunta correttamente.");
            } else {
                System.out.println("Errore: la città Milano è già presente.");
            }

            //rimuovo città noleggio
            if (yp.rimuoviCitta("Firenze")) {
                System.out.println("Città Firenze rimossa correttamente, rimangono:" + yp.elencoCittaConNoleggio());
            } else {
                System.out.println("Errore: la città Roma non esiste.");
            }

            if (yp.rimuoviCitta("Torino")) {
                System.out.println("Città Torino rimossa correttamente.");
            } else {
                System.out.println("Errore: la città Torino non esiste.");
            }

            //aggiungi persona
            yp.aggiungiPersona(P1);
            yp.aggiungiPersona(P2);
            yp.aggiungiPersona(P3);
            System.out.println("Persone iscritte dopo aggiunta:");
            for (Persona p : yp.getPersoneIscritte()) {
                System.out.println(p.getCognome());
            }

            //elimina persona
            yp.rimuoviPersona(P2);
            System.out.println("Persone iscritte dopo rimozione di P2:");
            for (Persona p : yp.getPersoneIscritte()) {
                System.out.println(p.getCognome());
            }

            //dato	il	nome	di	una	città,	restituire	la	collection	di	targhe	di	bus	disponibili	in	quella	citta
            ArrayList<Integer> targhe = new ArrayList<>();

            if (yp.targheAutobusInCitta("Roma", targhe)) {
                System.out.println("Targhe autobus a Roma: " + targhe);
            } else {
                System.out.println("Errore: la città Roma non esiste.");
            }

            //data	la	targa	di	un	autobus,	trovare	in	quale	citta’	e’	noleggiabile
            //  targa valida
            int targaValida = 126; // targa del bus1
            String cittaValida = yp.trovaCittaPerTarga(targaValida);

            if (cittaValida != null) {
                System.out.println("L'autobus con targa " + targaValida + " è noleggiabile a: " + cittaValida);
            } else {
                System.out.println("Autobus con targa " + targaValida + " non trovato in nessuna città.");
            }

            //  targa non valida
            int targaNonValida = 999; // targa che non esiste
            String cittaNonValida = yp.trovaCittaPerTarga(targaNonValida);

            if (cittaNonValida != null) {
                System.out.println("L'autobus con targa " + targaNonValida + " è noleggiabile a: " + cittaNonValida);
            } else {
                System.out.println("Autobus con targa " + targaNonValida + " non trovato in nessuna città.");
            }

            // Ordinamento per cognome
            yp.ordinaPersonePerCognome();
            System.out.println("Elenco persone ordinate per cognome:");
            for (Persona p : yp.getPersoneIscritte()) {
                System.out.println(p.getCognome());
            }

            // Contare il numero di persone iscritte
            int numeroIscritti = yp.numeroPersoneIscritte();
            System.out.println("Numero di persone iscritte: " + numeroIscritti);

            // Elenco delle città con noleggio
            ArrayList<String> cittaConNoleggio = yp.elencoCittaConNoleggio();
            System.out.println("Città con noleggio disponibili:");
            for (String nomeCitta : cittaConNoleggio) {
                System.out.println(nomeCitta);
            }
















        }

    }







}


