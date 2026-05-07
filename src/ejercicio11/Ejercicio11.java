package ejercicio11;

import java.util.Scanner;

public class Ejercicio11 {
	static double saldo = 1000;
	 static int opcion;
	static Scanner entrada = new Scanner(System.in);
	public static void main(String[] args) {
		menu();
		
		while (true) {
			switch (opcion) {
			case 1:
				verSaldo();
				break;
			case 2:
				depositar();
				break;
			case 3:
				retirar();
				break;
			case 4:
				salir();
				return;

			default:
				System.out.println("Opcion invalida");
				break;
			}menu();
		}
	}
	public static void menu() {
		System.out.println("-------MENU-------");
		System.out.println("1. Ver saldo actual");
		System.out.println("2. Depositar dinero");
		System.out.println("3. Retirar dinero");
		System.out.println("4. Salir");
		System.out.print("Ingrese una opcion: ");
		opcion = entrada.nextInt();
	}
	public static void verSaldo() {
		System.out.println("El dinero disponible que tiene es de: " + saldo);
	}
	
	public static void depositar() {
		System.out.print("Ingrese el dinero a depositar: ");
		double depositar = entrada.nextDouble();
		if(depositar > 0) {
			saldo = saldo + depositar;
		} else {
			System.err.println("Numero Invalido");
		}
	}
	
	public static void retirar() { 
		System.out.print("Ingrese el dinero a retirar: ");
		double retirar = entrada.nextDouble();
		if (retirar <= saldo && retirar > 0) {
			saldo = saldo - retirar;
			System.out.println("Dinero retirado correctamente");
		} else {
			System.err.println("Dinero insuficiente o numero Invalido"); 
		}
	}
	
	public static void salir() {
		System.out.println("Saliste del programa");
	}

}