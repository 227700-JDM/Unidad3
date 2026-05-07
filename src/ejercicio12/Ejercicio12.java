package ejercicio12;

import java.math.BigDecimal;
import java.util.Scanner;

public class Ejercicio12 {
	static Scanner entrada = new Scanner(System.in);
	public static void main(String[] args) {
		
		System.out.print("Ingrese un numero decimal: ");
		double numDecimal = entrada.nextDouble();
		
		double parteFraccionaria = parteDecimal(numDecimal);
		
		System.out.print("La parte fracionaria es:" + parteFraccionaria);
		
	}
	
	public static double parteDecimal(double numDecimal) {
		  BigDecimal bd = new BigDecimal(String.valueOf(numDecimal));
		    BigDecimal entero = new BigDecimal(bd.intValue());
		    return bd.subtract(entero).doubleValue(); 
		    
		  
		    
	}
	
}

