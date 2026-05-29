package EserciziSwitch;

import java.util.Scanner;

public class GiorniSettimana {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Inserire il numero");
		int n = scan.nextInt();
		
		
		
	        if (n <= 7) {
	        	switch (n) {
	        	case 1:
	        		System.out.println("Lunedì");
	        		break;
	        	case 2:
	        		System.out.println("Martedì");
	        		break;
	        	case 3:
	        		System.out.println("Mercoleì");
	        		break;
	        	case 4:
	        		System.out.println("Giovedì");
	        		break;
	        	case 5:
	        		System.out.println("Venedì");
	        		break;
	        	case 6:
	        		System.out.println("Sabato");
	        		break;
	        	case 7:
	        		System.out.println("domenica");
	        		break;
	        		default:
	        			System.out.println("I giorni della settimana sono solo 7");
	        			
	        	}
	        	
	        }
	        else {
	        	System.out.println("I giorni della settimana sono solo 7");
	        }
	        
	       

        scan.close();
    }
}
