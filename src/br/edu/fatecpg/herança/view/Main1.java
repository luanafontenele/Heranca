package br.edu.fatecpg.herança.view;
import br.edu.fatecpg.herança.model.*; 

public class Main1 {

	public static void main(String[] args) {
		Calculadora calc = new Calculadora();
		System.out.println("Soma: " + calc.soma(10, 5));
		System.out.println("Divisão: " + calc.divisao(10, 2));

	}

}
