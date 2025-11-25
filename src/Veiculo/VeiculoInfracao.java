package Veiculo;

import Motorista.MotoristaIdentificado;

public class VeiculoInfracao {
	String placa, modelo;
	MotoristaIdentificado nome_motorista;
	
	public VeiculoInfracao(String placa, String modelo, MotoristaIdentificado nome_motorista){
		this.placa = placa;
		this.modelo = modelo;
		this.nome_motorista = nome_motorista;
	}
	
	public String getPlaca() {
		return this.placa;
	}
	
	public String getModelo() {
		return this.modelo;
	}
}
