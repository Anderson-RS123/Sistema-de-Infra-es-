package PontosValores;

import Motorista.MotoristaIdentificado;

public abstract class Retira_pontos implements ValoresPontos{
	@Override
	public void calculo_infracao(String tipo_infracao, MotoristaIdentificado motorista) {
		
		if (tipo_infracao.equals("Leve")) {
			 motorista.reduzirPontos(3);
		}else if (tipo_infracao.equals("Media")) {
			motorista.reduzirPontos(4);
		}else if (tipo_infracao.equals("Grave")) {
			motorista.reduzirPontos(5);
		}else {
			motorista.reduzirPontos(7);
		}
	}
}
	