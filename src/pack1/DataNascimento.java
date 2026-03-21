package pack1;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;


public class DataNascimento {
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		while (true) {
		    try {
		        System.out.print("Dia: ");
		        int dia = teclado.nextInt();

		        System.out.print("Mês: ");
		        int mes = teclado.nextInt();

		        System.out.print("Ano: ");
		        int ano = teclado.nextInt();

		        contaIdade(dia, mes, ano);
		        break;

		    } catch (Exception e) {
		        System.out.println("Entrada inválida, tente novamente.");
		        teclado.nextLine(); // limpa o buffer
		    }
		}
		
		teclado.close();

	}
	
	public static void contaIdade(int dia, int mes, int ano) {
		
		try {
	        LocalDate hoje = LocalDate.now();
	        LocalDate nascimento = LocalDate.of(ano, mes, dia);

	        // Verifica se a data não é futura
	        if (nascimento.isAfter(hoje)) {
	            System.out.println("Data de nascimento não pode ser no futuro.");
	            return;
	        }

	        Period periodo = Period.between(nascimento, hoje);

	        System.out.println("A diferença é " 
	                + periodo.getYears() + " ano(s), "
	                + periodo.getMonths() + " mes(es) e "
	                + periodo.getDays() + " dia(s).");

	    } catch (Exception e) {
	        System.out.println("Data inválida! Verifique dia, mês e ano.");
	    }
	}
}
