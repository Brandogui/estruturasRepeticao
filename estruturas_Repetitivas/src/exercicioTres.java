import java.util.Scanner;

public class exercicioTres {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		int resp;
		int gas1 = 0; int alc2 = 0; int die3 = 0; int fim4 = 0;
		
		System.out.println("Digite 1 para Gasolina, 2 para Álcool, 3 Para Diesel ou 4 para finalizar");
		resp= sc.nextInt();
		
		while (resp != 4) {
			if (resp == 1) {
				gas1 += 1;
			}
			else if (resp == 2) {
				alc2 += 1;
			}
			else if (resp == 3) {
				die3 += 1;
			}
			else if (resp > 4 || resp <1) {
				
				while (resp > 4 || resp <1) {
					System.out.println("Digite um número válido ou 4 para voltar: ");
					resp= sc.nextInt();	
					}
				System.out.println("Digite 1 para Gasolina, 2 para Álcool, 3 Para Diesel ou 4 para finalizar");
			}
		
			
			else {
				
			}
						
		resp= sc.nextInt();
				
		}
		
		System.out.println("MUITO OBRIGADO");
		System.out.println("Gasolina: " + gas1);
		System.out.println("Alcool: " + alc2);
		System.out.println("Diesel: " + die3);
		
		sc.close();
		
	}
}