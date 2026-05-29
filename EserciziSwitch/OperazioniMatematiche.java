package EserciziSwitch;

import java.util.Scanner;

public class OperazioniMatematiche {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Inserire il primo numero");
		int num1 = scan.nextInt();
		System.out.println("Inserire il secondo numero");
		int num2 = scan.nextInt();
		System.out.println("Inserire l'operatore matematico");
		char operatore = scan.next().charAt(0);
		
		double risultato = 0;
		
		switch (operatore) {
    	case '+':
    		risultato = num1 + num2;
    		System.out.println("La somma è:" + risultato);
    		break;
    	case '-':
    		risultato = num1 - num2;
    		System.out.println("La differenza è:" + risultato);
    		break;
    	case '*':
    		risultato = num1 * num2;
    		System.out.println("Il prodotto è:" + risultato);
    		break;
    	case '/':
    		if (num2 !=0) {
    		risultato = num1 / num2;
    		System.out.println("Il risultato è:" + risultato);
    		} else  {
    			System.out.println("Impossibile dividere un numero per 0");
    		}
    		break;
    		default:
    			System.out.println("Non è un operatore matematico");
    			
    	}
	        
	       

        scan.close();
    }
}
