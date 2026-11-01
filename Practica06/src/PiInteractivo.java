import java.util.Scanner;

public class PiInteractivo{
	public static void main (String[] args){

		int dardosLanzados = 0;
		int dentro = 0;
		int aLanzar = 0; 

		while(aLanzar <= 0){

		Scanner dardosALanzar = new Scanner(System.in);

		System.out.println("===================================================================\n");
		System.out.print("Ingresa los dardos a lanzar: ");
		
		if(dardosALanzar.hasNextInt()){

			aLanzar = dardosALanzar.nextInt();

			if(aLanzar <= 0){

				System.out.println("Favor de ingresar un numero mayor a 0 \n");

			}

		}else{

			System.out.println("Favor de ingresar un numero cuyo un valor sea entero y mayor a 0 (o ingrese un valor menos grande)\n");

			}

		}

		while (dardosLanzados < aLanzar){

			//Se generar valores aleatorios para x y y
			double ejeX = Math.random();
			double ejeY = Math.random();

			//Se verifica si el dardo cayo dentro
			if(Math.pow(ejeX,2) + Math.pow(ejeY,2) <= 1){

				dentro++;
						
			}

				dardosLanzados++;

		}

		//Se estima pi con los valores obtenidos
		double pi = 4 * ((double)dentro / aLanzar);

		System.out.println("\n===================================================================\n");
		System.out.printf("Se lanzaron %d dardos a un circulo %nDentro del circulo cayeron %d dardos %nLo que nos da una aproximación de pi de %.6f %n", aLanzar, dentro, pi);
		System.out.println("\n===================================================================");

	}

	}