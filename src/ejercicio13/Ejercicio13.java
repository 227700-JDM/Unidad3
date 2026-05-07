package ejercicio13;

import java.util.Scanner;

import org.w3c.dom.html.HTMLFrameSetElement;

public class Ejercicio13 {

	static Scanner entrada = new Scanner(System.in);

	static int sumaVocales = 0;

	public static void main(String[] args) {
		System.out.print("ingrese frases: ");
		String frase = entrada.nextLine().toLowerCase();
		contarVocales(frase);

		System.out.print("La cantidad de vocales que hay son: " + sumaVocales);
	}

	public static void contarVocales(String frase) {
		;
		int caracter = cantCaracter(frase);
		for (int i = 0; i < cantCaracter(frase); i++) {
			if (frase.charAt(i) == 'a' || frase.charAt(i) == 'e' || frase.charAt(i) == 'i' || frase.charAt(i) == 'o'
					|| frase.charAt(i) == 'u') {
				sumaVocales++;
			}
		}
	}

	public static int cantCaracter(String frase) {
		int cantCaracteres = frase.length();
		return cantCaracteres;

	}

}
