/*
 * Objetivo: Pedir al usuario dos números y dependiendo de si el primero es mayor, menor o igual que el segundo le daremos tres posibles respuestas
 * Autor: Samuel Hierro
 * Fecha:09/10/2026
 */
package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Declaramos las variables
		int numero1,numero2;
		//Le pedimos al usuario dos números por pantalla
		System.out.println("Di un número: ");
		numero1 = teclado.nextInt();
		System.out.println("Di otro número: ");
		numero2 = teclado.nextInt();
		//Aquí vemos si uno de los numeros es mayor, menor o igual que el otro
		if (numero1 > numero2) {
			System.out.println("El primer número es mayor que el segundo");
			
		}else {
			if (numero1 == numero2) {
				System.out.println("El primer número y el segundo son iguales");
			}else {
				System.out.println("El primer número es menor que el segundo");
			}
		}
		

	}

}
