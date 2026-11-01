import java.util.Scanner;

public class CabanaDelMisterio{
	public static void main (String [] args){

		Scanner nombre = new Scanner(System.in);

		System.out.println("=============================================================================================\n");
		System.out.print("Ingrese el nombre completo del cliente: ");

		String nombreCliente = nombre.nextLine();
		char clasificacionCliente = 'x';

		while(clasificacionCliente != 'E' && clasificacionCliente != 'P' && clasificacionCliente != 'R'){

			Scanner clasificacion = new Scanner(System.in);

			System.out.print("Ingrese la clasificacion del cliente: ");

			clasificacionCliente = clasificacion.next().charAt(0);

			if(clasificacionCliente != 'E' && clasificacionCliente != 'P' && clasificacionCliente != 'R'){

				System.out.println("\nHay un error en la asignación de la clasificación del cliente favor de poner 'E' o 'P' o 'R'\n");

			}
		}

		double precioCliente = 0;

		while(precioCliente <= 0){

			Scanner precio = new Scanner(System.in);

			System.out.print("Ingrese el capital prestado: ");

			if(precio.hasNextDouble()){

				precioCliente = precio.nextDouble();

				if(precioCliente <= 0){

					System.out.println("\nFavor de ingresar un numero mayor a 0\n");

				}

			}else{

				System.out.println("\nFavor de ingresar un NUMERO que sea mayor que 0\n");

			}
		}

		double tasaAnual = -1;

		while(tasaAnual < 0){

			Scanner tasa = new Scanner(System.in);

			System.out.print("Ingrese la tasa base: ");

			if(tasa.hasNextDouble()){

				tasaAnual = tasa.nextDouble();

				if(tasaAnual < 0){

					System.out.println("\nFavor de ingresar un numero positivo\n");

				}

			}else{

				System.out.println("\nFavor de ingresar un NUMERO positivo\n");
			}
		}

		int plazoMeses = 0 ;

		while(plazoMeses <= 0){

			Scanner plazo = new Scanner(System.in);

			System.out.print("Ingrese el plazo en meses: ");

			if(plazo.hasNextInt()){

				plazoMeses = plazo.nextInt();

				if(plazoMeses <= 0){

					System.out.println("\nFavor de ingresar un numero mayor a 0\n");

				}

			}else{

				System.out.println("\nFavor de ingresar un NUMERO de valor entero y que sea mayor que 0 (o ingrese un valor menos grande)\n");
			}
		}

		System.out.println("\n=============================================================================================");


		//Esto es para restar o sumar la tasa dependiendo de la clasificación
		if(clasificacionCliente == 'R'){

			tasaAnual += 3;

		//Para que no se hagan negativos, la tasa minimo tiene que ser igual a 2
		}else if(clasificacionCliente == 'P' && tasaAnual >= 2){

			tasaAnual -= 2;
			
		}

		int opcion = -1;
		int fin = 1;
		int opEfectiva = 0;
		int errores = 0;

		while (fin != 0){

			while(opcion != 1 && opcion != 2 && opcion != 3 && opcion != 4 && opcion != 0){

				Scanner eleccion = new Scanner(System.in);

				System.out.println("\n##### Sistema de prestamos de la Cabania del misterio #####");
				System.out.println("> Las operaciones disponibles son");
				System.out.println("1) Cotizar con interes simple.");
				System.out.println("2) Cotizar con interes compuesto.");		
				System.out.println("3) Comparar interes simple y compuesto.");
				System.out.println("4) Cambiar el capital del prestamo.");
				System.out.println("0) Salir.");
				System.out.print("> Por favor, elige una opción :");

				if(eleccion.hasNextInt()){

					opcion = eleccion.nextInt();

					if (opcion != 1 && opcion != 2 && opcion != 3 && opcion != 4 && opcion != 0) {

						System.out.println("\n=============================================================================================");
						System.out.println("\nFavor de ingresar uno de los numeros validos\n");
						System.out.println("=============================================================================================");

						errores ++;
						
					}

				}else{

					System.out.println("\n=============================================================================================");
					System.out.println("\nFavor de ingresar uno de los NUMEROS validos\n");
					System.out.println("=============================================================================================");

					errores ++;
				}

				if(errores == 3){

					opcion = 0;

				}

			}

			opEfectiva ++;

			switch(opcion){

				case 1:

					tasaAnual = (tasaAnual/100);
					double plazosCliente = ((double)plazoMeses) / 12;
					double interes = (precioCliente * tasaAnual * plazosCliente);
					double total = precioCliente + interes;
					double mensualidad = total / plazoMeses;
					tasaAnual = tasaAnual * 100;

					System.out.println("\n=============================================================================================");
					System.out.println("\n### Opción 1 : Cotización de interés simple ###\n");
					System.out.println("- Nombre del cliente: " + nombreCliente);
					System.out.println("- Clasificacion: " + clasificacionCliente);
					System.out.printf("- Prestamo de: $%.2f %n" ,precioCliente);		
					System.out.println("- Tasa del: " + tasaAnual + "%");
					System.out.println("- Plazo de: " + plazoMeses + " meses");
					System.out.printf("> Interes simple: $%.2f %n",interes);
					System.out.printf("> Total con interes simple: $%.2f %n" ,total);
					System.out.println("\n=============================================================================================");

					opcion = -1;

					break;

				case 2:

					tasaAnual = (tasaAnual/100);
					double deuda = (double)(precioCliente);
					double tasaMensual = tasaAnual/12;

					System.out.println("\n=============================================================================================");
					System.out.println("\n### Opción 2 : Cotización de interés compuesto ###\n");
					
					//Se hace una tablita con el saldo acumulado
					System.out.println("=============================================================================================\n");
					System.out.println("     Tabla con el saldo acumulado\n");

					for(int i = 1; i <= plazoMeses; i++){

						deuda = (deuda) * (1 + tasaMensual);
						
						System.out.printf("En el mes %d se tiene un saldo de %.2f %n",i,deuda);

					}

					System.out.println("\n        Fin de la tabla\n");	

					double interesCompuesto = deuda - precioCliente;
					double saldoFinal = (precioCliente) * (Math.pow(1 + tasaMensual, plazoMeses));

					//A tasaAnual lo multiplico por 100 para que se haga entero y ya se imprima bonito
					tasaAnual = tasaAnual * 100;


					System.out.println("=============================================================================================\n");
					System.out.println("Nombre del cliente: " + nombreCliente);
					System.out.println("Clasificacion: " + clasificacionCliente);
					System.out.printf("Prestamo de: $%.2f %n" ,precioCliente);		
					System.out.println("Tasa del: " + tasaAnual + "%");
					System.out.println("Plazo de: " + plazoMeses + " meses");
					System.out.printf("Interes compuesto: $%.2f %n",interesCompuesto);
					System.out.printf("Total con interes compuesto: $%.2f %n" ,saldoFinal);
					System.out.println("\n=============================================================================================");

					opcion = -1;

					break;

				case 3: 

					tasaAnual = (tasaAnual/100);
					plazosCliente = ((double)plazoMeses) / 12;
					interes = (precioCliente * tasaAnual * plazosCliente);
					total = precioCliente + interes;
					mensualidad = total / plazoMeses;

					deuda = (double)(precioCliente);
					tasaMensual = tasaAnual/12;

					for(int i = 1; i <= plazoMeses; i++){

						deuda = (deuda) * (1 + tasaMensual);

					}

					interesCompuesto = deuda - precioCliente;
					saldoFinal = (precioCliente) * (Math.pow(1 + tasaMensual, plazoMeses));

					System.out.println("\n=============================================================================================");
					System.out.println("\n### Opción 3 : Comparación de intereses ###\n");
					System.out.println("Nombre del cliente: " + nombreCliente);
					System.out.printf("Prestamo de: $%.2f %n" ,precioCliente);
					System.out.printf("Total con interes simple: $%.2f %n" ,total);
					System.out.printf("Total con interes compuesto: $%.2f %n" ,saldoFinal);

					if(total < saldoFinal){

						double diferencia = (saldoFinal - total);

						System.out.printf("El interes compuesto es mayor que el simple por: $%.2f %n",diferencia);

					}else{

						double diferencia = (total - saldoFinal);

						System.out.printf("El interes simple es mayor que el compuesto por: $%.2f %n",diferencia);
					}

					System.out.println("\n=============================================================================================");

					tasaAnual = tasaAnual * 100;
					opcion = -1;

					break;

				case 4:

					precioCliente = 0;

					System.out.println("\n=============================================================================================");
					System.out.println("\n### Opción 4 : Cambiar el capital ###\n");

					while(precioCliente <= 0){

						Scanner precio = new Scanner(System.in);

						System.out.print("Ingrese el nuevo capital prestado: ");

						if(precio.hasNextDouble()){

							precioCliente = precio.nextDouble();

							if(precioCliente <= 0){

								System.out.println("\nFavor de ingresar un numero mayor a 0\n");

							}

						}else{

							System.out.println("\nFavor de ingresar un NUMERO que sea mayor que 0\n");

						}
					}

					System.out.println("\n=============================================================================================");

					opcion = -1;

					break;

				default: 

					opEfectiva -= 1;

					System.out.println("\n=============================================================================================\n");

					if(errores == 3){

						System.out.println("### Se llego al maximo de errores ###");

					}else{

						System.out.println("### Opción 0 : Salir ###");

					}

					System.out.println("Nombre del cliente: " + nombreCliente);
					System.out.println("Operaciones efectivas: " + opEfectiva);
					System.out.println("Cantidad de errores: " + errores);
					System.out.printf("Prestamo de: %.2f %n" ,precioCliente);
					System.out.println("Fin del programa, hasta pronto :)");
					System.out.println("\n=============================================================================================");


					fin = 0;

			}

			if(opEfectiva == 5){

				System.out.println("\n=============================================================================================\n");
				System.out.println("### Se llego al maximo de operaciones efectivas ###");
				System.out.println("Nombre del cliente: " + nombreCliente);
				System.out.println("Operaciones efectivas: " + opEfectiva);
				System.out.println("Cantidad de errores: " + errores);
				System.out.printf("Prestamo de: %.2f %n" ,precioCliente);
				System.out.println("Fin del programa, hasta pronto :)");
				System.out.println("\n=============================================================================================");

				fin = 0;

			}
		}	
	}

}