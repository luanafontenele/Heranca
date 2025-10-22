package br.edu.fatecpg.herança.model;

public class PagamentoCartao implements Pagamento{

	@Override
	public double calcularPagamento(double valor) {
		return valor + (valor * 0.05);
	}

	@Override
	public String emitirRecibo(double valorOriginal, double valorFinal) {
		return "Pagamento com cartão\nValor original: R$" + valorOriginal + "\nTaxa: 5%\nTotal pago: R$" + valorFinal;
	}
	
}
