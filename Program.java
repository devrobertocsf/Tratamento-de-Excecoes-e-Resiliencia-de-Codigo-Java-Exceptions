package exceções;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		try {
		String[] vetor = sc.nextLine().split(" ");
		int posicao = sc.nextInt();
		System.out.println(vetor[posicao]); 
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Você digitou uma posição que não existe!");
		} catch (InputMismatchException e) {
			System.out.println("Você digitou um caractere que não é número!");
		}
		
		System.out.println("Fim do progama!");
	sc.close();
	}

}
