package Infracao;

import Veiculo.VeiculoInfracao;

public class TipoInfracao {
	String tipo_infracao;
	double valor_infracao;
	int ponto_multa;
	VeiculoInfracao placa;
	
	public TipoInfracao(String tipo_infracao, double valor_infracao, int ponto_multa, VeiculoInfracao placa){
		this.tipo_infracao = tipo_infracao;
		this.valor_infracao = valor_infracao;
		this.ponto_multa = ponto_multa;
	}
	
	public String getTipo_infracao() {
		return this.tipo_infracao;
	}
	
	public double getValor_infracao() {
		return this.valor_infracao;
	}
	
	public int ponto_multa() {
		return this.ponto_multa;
	}
}
