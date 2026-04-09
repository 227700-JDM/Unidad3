package ejercicio9;

import java.util.Scanner;

public class Ejercicio9 {
	static Scanner entrada = new Scanner(System.in);
	
	static int opcion, puntaje, puntajeMax = 0;

	public static void main(String[] args) {
		menu();
		while(true){
			switch (opcion) {
		case 1:
			System.out.print("Ingrese su puntaje: ");
			puntaje = entrada.nextInt();
			if(puntaje > puntajeMax) {
			puntajeMax = puntaje;
			} break;
		case 2:
			System.out.println("Su mejor puntaje es: " + puntajeMax);
			break;
		case 3:
			System.out.println("Saliste del programa!");
			return;

		default:
			System.out.println("Opcion incorrecta");
			break;
			
		}menu();
		}
		}
	public static void menu() {
		System.out.println("\n----------MENU----------");
		System.out.println("1. Registrar puntaje");
		System.out.println("2. Mostrar mejor puntaje");
		System.out.println("3. Salir");
		System.out.print("\nSeleccione una opcion: ");
		opcion = entrada.nextInt();
		if (opcion <= 0) {
			System.out.println("No se pueden ingresar numero negativos");
		} else if(opcion > 3) {
			System.out.println("No se pueden ingresar numeros mayores a 3");
		}
}
	}