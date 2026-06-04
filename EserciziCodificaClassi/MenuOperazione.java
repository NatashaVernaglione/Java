package EserciziCodificaClassi;
import java.util.Scanner;
public class MenuOperazione {
	// Attributi
    private int numero1;
    private int numero2;
    
    public MenuOperazione(int a, int b) {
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



	        // Crea l'oggetto
	        MenuOperazione calc = new MenuOperazione(n1, n2);
	        int scelta = -1;
	     // Mostra il menu
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Addizione");
            System.out.println("2 - Sottrazione");
            System.out.println("3 - Moltiplicazione");
            System.out.println("4 - Divisione");
            System.out.println("0 - Esci");
            System.out.println("Scegli un'operazione:");
	        while (scelta != 0) {

	            scelta = scan.nextInt();

	            // Esegue l'operazione scelta
	            if (scelta == 1)
	                System.out.println("Risultato: " + calc.calcoloSomma());
	            else if (scelta == 2)
	                System.out.println("Risultato: " + calc.calcoloDifferenza());
	            else if (scelta == 3)
	                System.out.println("Risultato: " + calc.calcoloProdotto());
	            else if (scelta == 4)
	                System.out.println("Risultato: " + calc.calcoloResto());
	            else if (scelta == 0)
	                System.out.println("Arrivederci!");
	            else
	                System.out.println("Scelta non valida, riprova."); // ripete il menu
	        }
	   
	scan.close();
}
}