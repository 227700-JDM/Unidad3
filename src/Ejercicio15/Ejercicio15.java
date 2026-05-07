package Ejercicio15;

import java.util.Scanner;

public class Ejercicio15 {
	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {
		int datos = ingresoDatos();
		int promedio = calculo(datos);
		String resultado = logica(promedio);
		salida(resultado, promedio);

	}

	public static int ingresoDatos() {
		int suma = 0;
		for (int i = 1 ; i <= 3; i++) {
			System.out.print("Calificacion " + i + ": ");
			suma += entrada.nextInt();
		}
		return suma;
	}
	
	public static int calculo(int sumaTotal) {
		return sumaTotal / 3;
	}
	
	public static String logica(int estado) {
	return (estado >= 6) ? "aprobado" : "desaprobado";
	}
	
	public static void salida(String resultado, int promedio) {
		System.out.println("Su promedio es: " + promedio);
		System.out.println("Su estado es: " + resultado);
		
	}

}



/*
public static int ingresoDatos() {
    int suma = 0; // Cambiamos 'dato' por un acumulador
    for (int i = 1; i <= 3; i++) {
        System.out.print("Calificacion " + i + ": ");
        suma += entrada.nextInt(); // Sumamos las notas en lugar de sobrescribirlas
    }
    return suma; // Devolvemos el total de la suma
}

public static int calculo(int sumaTotal) {
    // Ahora dividimos el total de la suma por la cantidad de notas
    return sumaTotal / 3;
}

*/
