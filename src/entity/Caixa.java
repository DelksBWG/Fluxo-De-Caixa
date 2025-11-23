package entity;

import java.util.ArrayList;
import java.util.Date;

public class Caixa {
	private Double saldo;
	private Date dataAtual;
	private ArrayList<Ocorrencia> movimentacoes = new ArrayList<Ocorrencia>();
	
	public Caixa() {
		this.setSaldo(0.0);
		setDataAtual(new Date());
	}
	
	public Caixa(Date data) {
		this.setSaldo(0.0);
		setDataAtual(data);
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

	public Date getDataAtual() {
		return dataAtual;
	}

	public void setDataAtual(Date dataAtual) {
		this.dataAtual = dataAtual;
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
}
