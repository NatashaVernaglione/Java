package EserciziCicliFor;

import java.util.Scanner;

public class MoltiplicazioneN {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Inserire il  numero di termini");
		int n = scan.nextInt();

		for (int i = 0; i <= n; i++) {
				System.out.print(n + " x " + i+ " = " + (n*i) );
			System.out.println();
		}
		scan.close();
	}
}