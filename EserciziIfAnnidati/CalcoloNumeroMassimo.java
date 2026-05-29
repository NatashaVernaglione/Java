package EserciziIfAnnidati;
import java.util.Scanner;
public class CalcoloNumeroMassimo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire il primo numero
        System.out.println("Inserisci il primo numero");
        int a = scan.nextInt();
        // Chiediamo all'utente di inserire il secondo numero
        System.out.println("Inserisci il secondo numero");
        int b = scan.nextInt();
        // Chiediamo all'utente di inserire il terzo numero
        System.out.println("Inserisci il terzo numero");
        int c = scan.nextInt();
        // Chiediamo all'utente di inserire il quarto numero
        System.out.println("Inserisci il quarto numero");
        int d = scan.nextInt();
        

if (a > b){
    if (a > c){
        if (a > d) {
            System.out.println("Il numero massimo è " + a);
        } else {
            System.out.println("Il numero massimo è " + d);
        }
    } else {
        if (c > d) {
            System.out.println("Il numero massimo è " + c);
        } else {
            System.out.println("Il numero massimo è " + d);
        }
    }
} else {
    if (b > c){
        if (b > d) {
            System.out.println("Il numero massimo è " + b);
        } else {
            System.out.println("Il numero massimo è " + d);
        }
    } else {
        if (c > d) {
            System.out.println("Il numero massimo è " + c);
        } else {
            System.out.println("Il numero massimo è " + d);
        }
    }
}
scan.close();
    }
}
