package EserciziCodificaClassi;

public class Rettangolo {
	private int larghezza;
    private int altezza;

    // Costruttore
    public Rettangolo(int l, int a) {
    	//assegna il valore del paramentro
      this.larghezza = l;
      this.altezza = a;
    }

    // Metodo per calcolare l'area
    public int calcolaArea() {
        return larghezza * altezza;
    }
    
 // Metodo per calcolare il perimetro
    public int calcolaPerimetro() {
    	return 2 * (larghezza + altezza);
    }
}
