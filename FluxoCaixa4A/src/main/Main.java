package main;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

import entity.Caixa;
import entity.Ocorrencia;
import util.FuncoesRelatorio;

public class Main {
	public static void main(String[] args) {
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		Scanner sc = new Scanner(System.in);
		boolean ativo = true;
		ArrayList<Caixa> caixas = new ArrayList<Caixa>();
		while(ativo) {
			String print = "0 - Criar Caixa\n";
			if(caixas.size() > 0) {
				print += "1 - Abrir Caixa\n"
					   + "2 - Adicionar Transacoes\n"
					   + "3 - Ver Relatorio Periodo\n";
			}
			System.out.print(print);
			String dataInicialString = null;
			String dataFinalString = null;
			
			Date dataInicial = null;
			Date dataFinal = null;
			switch(sc.nextInt()) {
				case 0:
					System.out.print("\nInsira a data inicial do caixa no modelo DIA-MÊS-ANO:\n");
					sc.nextLine();
					dataInicialString = sc.nextLine();
					System.out.print("\nInsira a data final do caixa no modelo DIA-MÊS-ANO:\n");
					dataFinalString = sc.nextLine();
					try {
						dataInicial = formatter.parse(dataInicialString);
						dataFinal = formatter.parse(dataFinalString);
					} catch (NullPointerException e) {
						System.out.println("Valor Nulo");
					} catch (ParseException e) {
						System.out.println("Data Invalida");
					}
					if(dataInicial != null && dataFinal != null && dataInicial.before(dataFinal)) {
						Calendar cal = Calendar.getInstance();
						for(Date data = dataInicial; !data.after(dataFinal);) {
							boolean existe = false;
							for(int i = 0; i < caixas.size(); i++) {
								if(data == caixas.get(i).getData()) {
									existe = true;
								}
							}
							
							if(!existe) {
								Caixa caixa = new Caixa(data);
								caixas.add(caixa);
								caixas = FuncoesRelatorio.ordenarCaixas(caixas);
							}
							cal.setTime(data);
							cal.add(Calendar.MONTH, 1);
							data = cal.getTime();
						}
					} else {
						System.out.println("Valor Invalido");
					}
					break;
				case 1:
					if(caixas.size() > 0) {
						for(int i = 0; i < caixas.size(); i++) {
							System.out.println(i + " - " + caixas.get(i).toString(true));
						}
						int caixaEscolhido = sc.nextInt();
						if(caixas.get(caixaEscolhido) != null) {
							System.out.println(caixas.get(caixaEscolhido).toString(false));
						}
						break;
					}
				case 2:
					if(caixas.size() > 0) {
						boolean finalizado = false;
						ArrayList<Ocorrencia> movimentacoes = new ArrayList<Ocorrencia>();
						while(!finalizado) {
						System.out.println("Escolha uma caixa");
						for(int i = 0; i < caixas.size(); i++) {
							System.out.println(i + " - " + caixas.get(i).toString(true));
						}
						System.out.println("-1 - Sair");
						int caixaEscolhido = sc.nextInt();
						if(caixaEscolhido == -1) {
							finalizado = true;
						} else {
							if(caixas.get(caixaEscolhido) != null) {
								Ocorrencia movimentacao = new Ocorrencia();
								System.out.print("\nInsira o valor da transacao (No formato 0,00): ");
								movimentacao.setValor(sc.nextDouble());
								System.out.print("\nInsira o tipo de transacao (C = Crédito, D = Débito. Insira em Caps Lock): ");
								movimentacao.setTipo(sc.next().toCharArray()[0]);
								System.out.println("Agora dê uma breve descricao da transacao: ");
								sc.nextLine();
								movimentacao.setDescricao(sc.nextLine());
								movimentacao.setData(caixas.get(caixaEscolhido).getData());
								movimentacoes.add(movimentacao);
								Caixa[] caixaArray = new Caixa[caixas.size()];
								Ocorrencia[] movArray = new Ocorrencia[movimentacoes.size()];
								
								for(int i = 0; i < caixas.size(); i++) {
									caixaArray[i] = caixas.get(i);
								}
								
								for(int i = 0; i < movimentacoes.size(); i++) {
									movArray[i] = movimentacoes.get(i);
								}
								caixaArray = FuncoesRelatorio.processarMovimentacoes(caixaArray, movArray);
								for(int i = 0; i < caixas.size(); i++) {
									caixas.set(i, caixaArray[i]);
								}	
								movimentacoes = new ArrayList<Ocorrencia>();
								
							}
						}
						}					
						break;
					}
				case 3:
					if(caixas.size() > 0) {
						System.out.print("\nInsira a data inicial do periodo no modelo DIA-MÊS-ANO:\n");
						sc.nextLine();
						dataInicialString = sc.nextLine();
						System.out.print("\nInsira a data final do periodo no modelo DIA-MÊS-ANO:\n");
						dataFinalString = sc.nextLine();
						try {
							dataInicial = formatter.parse(dataInicialString);
							dataFinal = formatter.parse(dataFinalString);
						} catch (NullPointerException e) {
							System.out.println("Valor Nulo");
						} catch (ParseException e) {
							System.out.println("Data Invalida");
						}
						
						if(dataInicial != null && dataFinal != null && dataInicial.before(dataFinal)) {
							print = "\nCaixa do período " + formatter.format(dataInicial) + " até " + formatter.format(dataFinal) + "\n";	
							Double saldoAnterior = 0.0;
							int cont = 0;
							print += "\nSaldo Anterior: ";
							for(int i = 0; i < caixas.size(); i++) {
									Caixa caixa = caixas.get(i);
									if(!caixa.getData().after(dataFinal) && !caixa.getData().before(dataInicial)) {
										if(cont == 0) {
											cont++;
											if(i > 0) {
												saldoAnterior = caixas.get(i-1).getSaldo();
											}
											print += saldoAnterior;
										}
										for(int j = 0; j < caixa.getMovimentacoes().size(); j++) {
											Ocorrencia mov = caixa.getMovimentacoes().get(j);
											print += "\n(" + formatter.format(mov.getData()) + ") " + mov.toString();
									}
										
									if(i == caixas.size()-1) {
										print += "\nSaldo Total do Periodo: " + (caixa.getSaldo() - saldoAnterior) + "\n";
									} else if(caixas.get(i+1).getData().after(dataFinal)) {
										print += "\nSaldo Total do Periodo: " + (caixa.getSaldo() - saldoAnterior) + "\n";
									}
								}
							}
							System.out.print(print);
						} else {
							System.out.println("Valor Invalido");
						}
						break;
					}
				default:
					System.out.println("Valor Invalido");
			}
		}
	}
}
