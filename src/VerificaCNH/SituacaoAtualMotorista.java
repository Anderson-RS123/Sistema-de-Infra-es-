package VerificaCNH;

import Motorista.MotoristaIdentificado;

public class SituacaoAtualMotorista implements SituacaoCNH{
	@Override
	public void situacao_cnh(MotoristaIdentificado motorista) {
		if (motorista.getPontos_cnh() < 10) {
			System.out.println("A situacao da CNH do motorista " + motorista.getNome_motorista() + " eh regular, com " + motorista.getPontos_cnh() + " pontos.");
		}else if (motorista.getPontos_cnh() < 20) {
			System.out.println("A situacao da CNH do motorista " + motorista.getNome_motorista() + " está em risco de suspencao, com " + motorista.getPontos_cnh() + " pontos.");
		} else if (motorista.getPontos_cnh() >= 20){
			System.out.println("O motorista " + motorista.getNome_motorista() + " perdeu a CNH.");
		}else {
			System.out.println("Erro inesperado.");
		}
	}
}
