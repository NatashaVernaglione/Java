package EserciziCodificaClassi;

public class Orario {
	private int ore;
    private int minuti;
    private int secondi;
    
    // Costruttore
    public Orario(int h, int m, int s) {
    	//assegna il valore del paramentro
      this.ore = h;
      this.minuti = m;
      this.secondi = s;
    }
    
    //metodo ValidaOrario
    public boolean validaOrario() {
    	 return (ore >= 0 && ore <= 23) &&
                 (minuti >= 0 && minuti <= 59) &&
                 (secondi >= 0 && secondi <= 59);
    }
    public void aggiungiOrario(Orario altroOrario) {
        // Somma i secondi e calcola il riporto verso i minuti
        int totaleSecondi = this.secondi + altroOrario.secondi;
        this.secondi = totaleSecondi % 60;
        int riportoMinuti = totaleSecondi / 60;

        // Somma i minuti (incluso il riporto) e calcola il riporto verso le ore
        int totaleMinuti = this.minuti + altroOrario.minuti + riportoMinuti;
        this.minuti = totaleMinuti % 60;
        int riportoOre = totaleMinuti / 60;

        // Somma le ore (incluso il riporto) e normalizza su 24 ore
        this.ore = (this.ore + altroOrario.ore + riportoOre) % 24;
    }
    public void sottraiOrario(Orario altroOrario) {
        // Sottrae i secondi e gestisce il prestito dai minuti
        int diffSecondi = this.secondi - altroOrario.secondi;
        if (diffSecondi < 0) {
            diffSecondi += 60;  // Prende 60 secondi in prestito dai minuti
            this.minuti--;      // Scala un minuto
        }
        this.secondi = diffSecondi;

        // Sottrae i minuti e gestisce il prestito dalle ore
        int diffMinuti = this.minuti - altroOrario.minuti;
        if (diffMinuti < 0) {
            diffMinuti += 60;   // Prende 60 minuti in prestito dalle ore
            this.ore--;         // Scala un'ora
        }
        this.minuti = diffMinuti;

        // Sottrae le ore e normalizza su 24 ore (gestisce valori negativi)
        int diffOre = this.ore - altroOrario.ore;
        if (diffOre < 0) {
            diffOre += 24;      // Wrap: es. -1 ora → 23 ore
        }
        this.ore = diffOre;
    }
    
    
}
