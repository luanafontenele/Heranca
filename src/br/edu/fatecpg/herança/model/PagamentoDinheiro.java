package br.edu.fatecpg.herança.model;

public class PagamentoDinheiro implements Pagamento {

	@Override
	public double calcularPagamento(double valor) {
		return valor - (valor - 0.10);
	}

	@Override
	public String emitirRecibo(double valorOriginal, double valorFinal) {
		return "Pagamento em dinheiro \nValor original: R$" + valorOriginal + "\nDesconto: 10%\nTotal pago: R$" + valorFinal;
	}

}
