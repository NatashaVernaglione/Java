package EserciziSwitch;
import java.util.Scanner;
public class CoversioneUnitaMisura {
	public static void main(String[] args) {
        java.util.Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire il giorno
        System.out.println("Inserisci l'unità di misura");
        String unMisura = scan.nextLine();
        
        String UnMisura = unMisura.toUpperCase();//
       
    switch (UnMisura) {
    case "KG":
    	System.out.println("Nel sistema internazionale corrisponde all'unità di misura del peso, ovvero ai CHILOGRAMMI");
    	break;
    case "M":
    	System.out.println("Nel sistema internazionale corrisponde all'unità di misura della lunghezza, ovvero ai METRI");
    	break;
    case "L":
    	System.out.println("Nel sistema internazionale corrisponde all'unità di misura di METRI CUBI");
    	break;
    default:
		System.out.println("Nel sistema internazionale non esiste");
    }
       
        
        scan.close();
	}
}
