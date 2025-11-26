package util;

import java.text.SimpleDateFormat;
import java.util.ArrayList;

import entity.Caixa;
import entity.Ocorrencia;

public class FuncoesRelatorio {
	public static Caixa[] processarMovimentacoes(Caixa[] caixas, Ocorrencia[] movimentacoes) {
		for(int i = 0; i < movimentacoes.length; i++) {
			boolean movimentado = false;
			for(int j = 0; j < caixas.length; j++) {
				if(movimentacoes[i].getData() == caixas[j].getData()) {
					Double saldoAnterior = caixas[j].getSaldo();
					caixas[j].addMovimentacao(movimentacoes[i]);
					movimentado = true;
					if(j < caixas.length-1) {
						for(int k = j+1; k < caixas.length; k++) {
							caixas[k].setSaldo(caixas[k].getSaldo() - saldoAnterior + caixas[j].getSaldo());
						}
					}
				}
			}
			if(!movimentado) {
				System.out.println("Data de operacao" +
						new SimpleDateFormat("dd-MM-yyyy").format(movimentacoes[i].getData()) 
						+ " sem Caixa");
			}
			
		}
		return caixas;
	};
	
	public static ArrayList<Caixa> ordenarCaixas(ArrayList<Caixa> caixas) {
		int n = caixas.size();
		for(int i = 0; i < n-1; i++) {
			for(int j = 0; j < n-1; j++) {
				if(caixas.get(j).getData().after(caixas.get(j+1).getData())) {
					Caixa temp = caixas.get(j);
					caixas.set(j, caixas.get(j+1));
					caixas.set(j+1, temp);
				}
			}
		}
		return caixas;
	}
}
