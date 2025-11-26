package entity;

import java.util.Date;

public class Ocorrencia {
	private Double valor;
	private char tipo;
	private String descricao;
	private Date data;
	
	public Ocorrencia() {
		
	}

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}

	public char getTipo() {
		return tipo;
	}

	public void setTipo(char tipo) {
		this.tipo = tipo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}
	
	public String toString() {
		return getValor() + Character.toString(getTipo()) + " - " + getDescricao();
	}
}
