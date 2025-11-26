package entity;

import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Caixa {
	private Double saldo;
	private Date data;
	private ArrayList<Ocorrencia> movimentacoes = new ArrayList<Ocorrencia>();
	
	public Caixa() {
		this.setSaldo(0.0);
		setData(new Date());
	}
	
	public Caixa(Date data) {
		this.setSaldo(0.0);
		setData(data);
	}

	public Double getSaldo() {
		return saldo;
	}

	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}
	
	private void aumentarSaldo(Double valor) {
		this.saldo += valor;
	}
	
	private void diminuirSaldo(Double valor) {
		this.saldo -= valor;
	}

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public ArrayList<Ocorrencia> getMovimentacoes() {
		return movimentacoes;
	}

	public void setMovimentacoes(ArrayList<Ocorrencia> movimentacoes) {
		this.movimentacoes = movimentacoes;
	}
	
	public void addMovimentacao(Ocorrencia movimentacao) {
		if(movimentacao.getTipo() == 'C') {
			aumentarSaldo(movimentacao.getValor());
			this.movimentacoes.add(movimentacao);	
		} else if (movimentacao.getTipo() == 'D') {
			diminuirSaldo(movimentacao.getValor());
			this.movimentacoes.add(movimentacao);	
		} else {
			System.out.println("Movimentação Inválida");
		}
	}
	
	public String toString(boolean simplificado) {
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String string = formatter.format(getData());
		if(simplificado) {
			string += " - " + getSaldo();
		} else {
			String mov = "";
			Double movimentacoesSaldo = 0.0;
			for(int i = 0; i < getMovimentacoes().size(); i++) {
				mov += "\n" + getMovimentacoes().get(i).toString();
				if(getMovimentacoes().get(i).getTipo() == 'C') {
				movimentacoesSaldo += getMovimentacoes().get(i).getValor();
			} else if(getMovimentacoes().get(i).getTipo() == 'D') {
				movimentacoesSaldo -= getMovimentacoes().get(i).getValor();
			}
			}
			string += "\nSaldo anterior - " + (getSaldo() - movimentacoesSaldo);
			string += mov;
			string += "\nSaldo final - " + getSaldo();
		}
		return string;
	}
}
