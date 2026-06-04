package EserciziCodificaClassi;
import java.util.Scanner;
public class ScegliOperazione {
	// Attributi
    private int numero1;
    private int numero2;
    private char operatore;
    
    public ScegliOperazione(int a, int b, char o) {
        this.numero1 = a;
        this.numero2 = b;
        this.operatore = o;
        }
    
   
    
 // Metodo per calcolare la somma
    public int calcoloSomma() {
        return numero1 + numero2;
    }
    
 // Metodo per calcolare la differenza
    public int calcoloDifferenza() {
        return numero1 - numero2;
    }
    
 // Metodo per calcolare il prodotto
    public int calcoloProdotto() {
        return numero1 * numero2;
    }
    
 // Metodo per calcolare il resto
    public int calcoloResto() {
        return numero1 / numero2;
    }
	
 // Metodo che esegue l'operazione scelta dall'utente
    public void sceltaOperatore() {
        if (operatore == '+')
            System.out.println("Risultato: " + calcoloSomma());
        else if (operatore == '-')
            System.out.println("Risultato: " + calcoloDifferenza());
        else if (operatore == '*')
            System.out.println("Risultato: " + calcoloProdotto());
        else if (operatore == '/')
            System.out.println("Risultato: " + calcoloResto());
        else
            System.out.println("Operatore non valido");
    }
    
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 //inserire i numeri
		 System.out.println("Inserisci il primo numero intero");
	       int n1 = scan.nextInt();
	    System.out.println("Inserisci il secondo numero intero");
	        int n2 = scan.nextInt();
	    System.out.println("Inserisci l'operatore");
	    char op = scan.next().charAt(0);

        // Crea l'oggetto passando i valori al costruttore
	   ScegliOperazione calc = new ScegliOperazione(n1, n2, op);
	  
	   //risultati
	   calc.sceltaOperatore();
	   
	scan.close();
}
}