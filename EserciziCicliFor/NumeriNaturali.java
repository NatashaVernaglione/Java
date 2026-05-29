package EserciziCicliFor;

import java.util.Scanner;

public class NumeriNaturali {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Inserire il  numero di termini");

		for (int i = 1; i <= 10; i++) {
				System.out.print(i + " ");
		}
		scan.close();
	}
}