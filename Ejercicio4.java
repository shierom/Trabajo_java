/*
 * Objetivo: Hacer la nota media de un alumno, presentarle su media hacia arriba y hacia abajo y decirle si ha pasado los requisitos o no 
 * Autor: Samuel Hierro
 * Fecha: 19/10/2026
 */
package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Declaramos las variables
		final double NOTAREQUERIDA = 8;
		double notaQuimica,notaBiologia,notaMatematicas,notaHistoria;
		//Le pedimos por pantalla al usuario los siguientes datos
		System.out.println("Di tu nota de Biología: ");
		notaBiologia = teclado.nextDouble();
		System.out.println("Di tu nota de Matemáticas: ");
		notaMatematicas = teclado.nextDouble();
		System.out.println("Di tu nota de Química: ");
		notaQuimica = teclado.nextDouble();
		System.out.println("Di tu nota de Historia: ");
		notaHistoria = teclado.nextDouble();
		//Declaramos la media como constante
		final double MEDIA = (notaQuimica + notaBiologia + notaMatematicas + notaHistoria)/4;
		//Le enseñamos por pantalla el resultado de su media redondeada hacia arriba y hacia abajo
		System.out.println("Tu nota media es de " + MEDIA);
		System.out.println("Tu nota media redondeada hacia arriba es de " + Math.ceil(MEDIA));
		System.out.println("Tu nota media redondeada hacia abajo es de  " + Math.floor(MEDIA));
		//Comprobamos si ha pasado los requisitos mínimos con la media 
		if (MEDIA > NOTAREQUERIDA) {
			System.out.println("Puede acceder a los estudios superiores");
			
		}else {
			System.out.println("Lo sentimos pero no ha logrado pasar el requerimiento basico para entrar a los estudios superiores");
		}
		
	}

}
