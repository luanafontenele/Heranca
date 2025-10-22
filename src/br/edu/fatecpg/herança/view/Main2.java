package br.edu.fatecpg.herança.view;
import br.edu.fatecpg.herança.model.*;

public class Main2 {

	public static void main(String[] args) {
		double valor = 100.0;
		
		PagamentoCartao cartao = new PagamentoCartao();
		double valorCartao = cartao.calcularPagamento(valor);
		System.out.println(cartao.emitirRecibo(valor, valorCartao));
		
		System.out.println("-------------------");
		
		PagamentoDinheiro dinheiro = new PagamentoDinheiro();
		double valorDinheiro = dinheiro.calcularPagamento(valor);
		System.out.println(dinheiro.emitirRecibo(valor, valorDinheiro));

	}

}
