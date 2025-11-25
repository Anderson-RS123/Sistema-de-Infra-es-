package Main;

import Motorista.MotoristaIdentificado;
import PontosValores.Retira_pontos;
import PontosValores.ValoresPontos;
import Veiculo.VeiculoInfracao;
import VerificaCNH.SituacaoAtualMotorista;
import VerificaCNH.SituacaoCNH;
import Infracao.TipoInfracao;


public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MotoristaIdentificado m1 = new MotoristaIdentificado("Anderson", "1934790234", 0);
		VeiculoInfracao v1 = new VeiculoInfracao("ABC1234", "Hilux", m1); 
		TipoInfracao i1 = new TipoInfracao("Leve", 88.30, 3, v1);
		ValoresPontos r1 = new Retira_pontos() {};
		r1.calculo_infracao(i1.getTipo_infracao(), m1);
		SituacaoCNH cnh1 = new SituacaoAtualMotorista() {};
		cnh1.situacao_cnh(m1);
		
		TipoInfracao i11 = new TipoInfracao("Leve", 88.30, 3, v1);
		r1.calculo_infracao(i11.getTipo_infracao(), m1);
		cnh1.situacao_cnh(m1);
		

		
		MotoristaIdentificado m2 = new MotoristaIdentificado("Leonam", "1934790233", 0);
		VeiculoInfracao v2 = new VeiculoInfracao("AEC1214", "Ferrari", m2); 
		TipoInfracao i2 = new TipoInfracao("Grave", 88.30, 3, v2);
		ValoresPontos r2 = new Retira_pontos() {};
		r2.calculo_infracao(i2.getTipo_infracao(), m2);
		SituacaoCNH cnh2 = new SituacaoAtualMotorista() {};
		cnh2.situacao_cnh(m2);
		
		TipoInfracao i22 = new TipoInfracao("Leve", 88.30, 3, v2);
		r1.calculo_infracao(i22.getTipo_infracao(), m2);
		cnh1.situacao_cnh(m2);
		
		TipoInfracao i23 = new TipoInfracao("Gravissima", 88.30, 3, v2);
		r1.calculo_infracao(i23.getTipo_infracao(), m2);
		cnh1.situacao_cnh(m2);
		
		TipoInfracao i24 = new TipoInfracao("Gravissima", 88.30, 3, v2);
		r1.calculo_infracao(i24.getTipo_infracao(), m2);
		cnh1.situacao_cnh(m2);
	}

}
