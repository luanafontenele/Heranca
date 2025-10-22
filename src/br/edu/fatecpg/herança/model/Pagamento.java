package br.edu.fatecpg.herança.model;

public interface Pagamento {
	double calcularPagamento(double valor);
	String emitirRecibo(double valorOriginal, double valorFinal);
}
