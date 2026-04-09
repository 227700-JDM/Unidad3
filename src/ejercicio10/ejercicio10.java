package ejercicio10;

import java.util.Scanner;

public class ejercicio10 {
	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {
		pedirDatos(args);
	}
	
	public static void pedirDatos(String[] args) {
		System.out.print("Ingrese el nombre del producto: ");
		String nomProducto = entrada.next();
		System.out.print("Ingrese el precio del producto: ");
		double precio = entrada.nextDouble();
		
		imprimirEtiqueta(nomProducto, precio);
	}
	
	public static void imprimirEtiqueta(String nomProducto, double precio) {
		System.out.println("Nombre del producto: " + nomProducto);
		System.out.println("Precio del producto: " + precio);
	}

}
