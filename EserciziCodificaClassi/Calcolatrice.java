package EserciziCodificaClassi;
import java.util.Scanner;
public class Calcolatrice {
	// Attributi
    private int numero1;
    private int numero2;
    
    public Calcolatrice(int a, int b) {
        this.numero1 = a;
        this.numero2 = b;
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
	
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 //inserire i numeri
		 System.out.println("Inserisci il primo numero intero");
	       int n1 = scan.nextInt();
	    System.out.println("Inserisci il secondo numero intero");
	        int n2 = scan.nextInt();

        // Crea l'oggetto passando i valori al costruttore
	   Calcolatrice calc = new Calcolatrice(n1, n2);
	  
	   //risultati
	    System.out.println("La somma è: " + calc.calcoloSomma());
	    System.out.println("La differenza è: " + calc.calcoloDifferenza());
	    System.out.println("Il prodotto è: " + calc.calcoloProdotto());
	    System.out.println("Il resto è: " + calc.calcoloResto());

	scan.close();
}
}