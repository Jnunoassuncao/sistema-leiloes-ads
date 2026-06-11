package project;

import java.util.Date;

/**
 * Representa uma proposta de compra submetida por um comprador num leilão.
 *
 * Cada licitação possui um identificador único gerado automaticamente, o valor
 * proposto, a data e hora de submissão e o comprador que a efetuou.
 */
public class Licitacao {
	
	private int id;
	private double valor;
	private Date dataHora;
	private User comprador;
	private static int contador = 0;
	
	/**
	 * Cria uma nova licitação com o valor, a data/hora e o comprador indicados.
	 *
	 * O identificador da licitação é gerado automaticamente através de um contador
	 * estático, garantindo unicidade entre todas as licitações criadas.
	 *
	 * @param valor valor proposto pelo comprador
	 * @param dataHora data e hora em que a licitação foi submetida
	 * @param comprador utilizador que submeteu a licitação
	 */
	public Licitacao(double valor, Date dataHora, User comprador) {
		this.id = ++contador;
		this.valor = valor;
		this.dataHora = dataHora;
		this.comprador = comprador;
	}

	/** @return identificador único da licitação */
	public int getId() {
		return id;
	}

	/** @return valor proposto nesta licitação */
	public double getValor() {
		return valor;
	}

	/** @return data e hora de submissão da licitação */
	public Date getDataHora() {
		return dataHora;
	}

	/** @return comprador que submeteu esta licitação */
	public User getComprador() {
		return comprador;
	}


	/**
	 * Altera o identificador da licitação.
	 * @param id novo identificador
	 */
	public void setId(int id) {
		this.id = id;
	}

	/**
	 * Altera o valor da licitação.
	 * @param valor novo valor
	 */
	public void setValor(double valor) {
		this.valor = valor;
	}

	/**
	 * Altera a data e hora da licitação.
	 * @param dataHora nova data e hora
	 */
	public void setDataHora(Date dataHora) {
		this.dataHora = dataHora;
	}

	/** @return comprador que submeteu esta licitação */
	public User obterComprador() {
		return comprador;
	}
	
	/** @return valor proposto nesta licitação */
	public double obterValor() {
		return valor;
	}


	
	
	
	
	
	
}
