package EserciziSwitch;

import java.util.Scanner;

public class ClassificazioneLettere {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Inserire un carattere");
		char carattere = scan.next().charAt(0);
		
		
		switch (carattere) {
    	case 'a':
    		System.out.println("Il carattere "+ carattere + " è una vocale");
    		break;
    	case 'e':
    		System.out.println("Il carattere "+ carattere + " è una vocale");
    		break;
    	case 'i':
    		System.out.println("Il carattere "+ carattere + " è una vocale");
    		break;
    	case 'o':
    		System.out.println("Il carattere "+ carattere + " è una vocale");
    		break;
    	case 'u':
    		System.out.println("Il carattere "+ carattere + " è una vocale");
    		break;
    		default:
    			System.out.println("Il carattere "+ carattere + " non è una vocale");
    			
    	}
	        
	       

        scan.close();
    }
}
