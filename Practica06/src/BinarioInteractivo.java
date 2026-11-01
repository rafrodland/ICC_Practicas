import java.util.Scanner;

public class BinarioInteractivo{
	public static void main (String [] args){
	
		char continuar = 's';

		while(continuar == 's' || continuar == 'S'){

			String binario = "";
			int numAConvertir = -1;
			int cociente = -1;
			int residuo;
			
			while(numAConvertir < 0){

				Scanner numero = new Scanner(System.in);

				System.out.println("\n===================================================================\n");
				System.out.print("Ingrese el numero que desea convertir a binario: ");

				if(numero.hasNextInt()){

					numAConvertir = numero.nextInt();

					if(numAConvertir < 0){

						System.out.println("Favor de ingresar un valor positivo\n");

					}

				}else{

					System.out.println("Favor de ingresar un numero cuyo un valor sea entero y positivo (o ingrese un valor menos grande) \n");
				}
			}

			if(numAConvertir == 0){

				System.out.println("El numero 0 en binario es: 0");
				System.out.println("\n===================================================================\n");

			}else{

				int original = numAConvertir;

				while(cociente != 0){

					cociente = (numAConvertir / 2);
					residuo = (numAConvertir % 2);
					binario = residuo + binario;
					numAConvertir = cociente;
				}

				System.out.println("El numero " + original + " en binario es: " + binario);
				System.out.println("\n===================================================================\n");

			}

			Scanner sc = new Scanner(System.in);

			System.out.print("¿Quiere convertir otro numero? (S/N): ");

			continuar = sc.next().charAt(0);
		}

	}
}