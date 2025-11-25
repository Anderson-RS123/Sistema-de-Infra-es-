package Motorista;

public class MotoristaIdentificado {
	String nome_motorista, nr_cnh;
	int pontos_cnh;
	
	public MotoristaIdentificado(String nome_motorista, String nr_cnh, int pontos_cnh){
		this.nome_motorista = nome_motorista;
		this.nr_cnh = nr_cnh;
		this.pontos_cnh = pontos_cnh;
	}
	
	public String getNome_motorista() {
		return this.nome_motorista;
	}
	
	public String getNr_cnh() {
		return this.nr_cnh;
	}
	
	public int getPontos_cnh() {
		return this.pontos_cnh;
	}
	
	public void reduzirPontos(int p) {
        this.pontos_cnh += p;
    }
}
