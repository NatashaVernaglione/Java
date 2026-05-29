package EserciziSwitch;
import java.util.Scanner;
public class PrefissoTelefonico {
	public static void main(String[] args) {
        java.util.Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire il giorno
        System.out.println("Inserisci la sigla del paese");
        String paese = scan.nextLine();
        
        String Paese = paese.toUpperCase();//
       
    switch (Paese) {
    case "IT":
    	System.out.println("Il prefisso è +39");
    	break;
    case "FR":
    	System.out.println("Il prefisso è +33");
    	break;
    case "DE":
    	System.out.println("Il prefisso è +39");
    	break;
    case "ES":
    	System.out.println("Il prefisso è +34");
    	break;
    case "GB":
    	System.out.println("Il prefisso è +44");
    	break;
    case "CH":
    	System.out.println("Il prefisso è +41");
    	break;
    case "AT":
    	System.out.println("Il prefisso è +43");
    	break;
    case "BE":
    	System.out.println("Il prefisso è +32");
    	break;
    case "NL":
    	System.out.println("Il prefisso è +31");
    	break;
    case "GR":
    	System.out.println("Il prefisso è +30");
    	break;
    case "PT":
    	System.out.println("Il prefisso è +351");
    	break;
    case "IE":
    	System.out.println("Il prefisso è +353");
    	break;
    case "SE":
    	System.out.println("Il prefisso è +46");
    	break;
    case "NO":
    	System.out.println("Il prefisso è +47");
    	break;
    case "DK":
    	System.out.println("Il prefisso è +45");
    	break;
    case "FI":
    	System.out.println("Il prefisso è +358");
    	break;
    default:
		System.out.println("Il prefisso non è in memoria");
    }
       
        
        scan.close();
	}
}
