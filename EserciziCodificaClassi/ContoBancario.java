package EserciziCodificaClassi;

public class ContoBancario {
    private double saldo;

    // Costruttore: inizializza il saldo (se negativo, lo imposta a 0)
    public ContoBancario(double saldoIniziale) {
        if (saldoIniziale < 0)
        saldo = 0;
        else
        saldo = saldoIniziale;
    }

    // Metodo per depositare denaro (solo valori positivi)
    public boolean deposita(double importo) {
        if (importo <= 0) {
            return false;
        }
        saldo += importo;
        return true;
    }

    // Metodo per prelevare denaro (se sufficiente, aggiorna il saldo)
    public boolean preleva(double importo) {
        if (importo < 0 || importo > saldo) {
            return false;
        }
        saldo -= importo;
        return true;
    }

    // Metodo per ottenere il saldo attuale
    public double getSaldo() {
        return saldo;
    }
}
