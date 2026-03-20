package pack1;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;


public class DataNascimento {
	public static void main(String[] args) {
		System.out.println("digite sua data de nascimento: ");
		System.out.print("dia: ");
		
		Scanner teclado = new Scanner(System.in);
		int dia = teclado.nextInt();
		System.out.print("mes: ");
		int mes = teclado.nextInt();
		System.out.print("ano: ");
		int ano = teclado.nextInt();
		contaIdade(dia, mes, ano);

	}
	public static void contaIdade(int dia, int mes, int ano) {
		LocalDate primeiraData = LocalDate.now();
		LocalDate segundaData = LocalDate.of(ano, mes, dia);
		
		Period periodo = Period.between(segundaData, primeiraData);
		
		int dias = periodo.getDays();
		int meses = periodo.getMonths();
		int anos = periodo.getYears();
		
		System.out.println("A diferença é " + anos + " ano(s), " 
				+ meses + " mes(es) e "		
				+ dias + " dia(s). ");
		
	}
}
