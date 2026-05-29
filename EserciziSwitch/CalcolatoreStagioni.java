package EserciziSwitch;

import java.util.Scanner;

public class CalcolatoreStagioni {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Inserire il numero");
		int n = scan.nextInt();
		
		
		switch (n) {
    	case 1:
    		System.out.println("Inverno");
    		break;
    	case 2:
    		System.out.println("Inverno");
    		break;
    	case 3:
    		System.out.println("Primavera");
    		break;
    	case 4:
    		System.out.println("Primavera");
    		break;
    	case 5:
    		System.out.println("Primavera");
    		break;
    	case 6:
    		System.out.println("Estate");
    		break;
    	case 7:
    		System.out.println("Estate");
    		break;
    	case 8:
    		System.out.println("Estate");
    		break;
    	case 9:
    		System.out.println("Autunno");
    		break;
    	case 10:
    		System.out.println("Autunno");
    		break;
    	case 11:
    		System.out.println("Autunno");
    		break;
    	case 12:
    		System.out.println("Inverno");
    		break;
    		default:
    			System.out.println("I mesi in un anno sono solo 12");
    			
    	}
	        
	       

        scan.close();
    }
}
