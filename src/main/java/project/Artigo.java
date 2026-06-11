package project;

import java.util.Date;

/**
 * Representa um artigo que pode ser colocado em leilão.
 * 
 * Cada artigo possui um identificador único gerado automaticamente, uma descrição,
 * um valor associado e uma data de registo. Esta classe pertence à camada de negócio
 * e é utilizada na criação de leilões.
 */
public class Artigo {
	
	private int id;
	private String descricao;
	private double valor;
	private Date data;
	private static int contador = 0;
	
	/**
	 * Cria um novo artigo com a descrição, o valor e a data indicados.
	 * 
	 * O identificador do artigo é gerado automaticamente através de um contador
	 * estático, garantindo que cada artigo criado possui um id diferente.
	 * 
	 * @param descricao descrição textual do artigo
	 * @param valor valor associado ao artigo
	 * @param data data de registo ou criação do artigo
	 */
	public Artigo(String descricao, double valor, Date data) {
		this.id = ++contador;
		this.descricao = descricao;
		this.valor = valor;
		this.data = data;
	}


	// getters and setters
	
	/**
	 * Devolve o identificador único do artigo.
	 * 
	 * @return id do artigo
	 */
	public int getId() {
		return id;
	}

	/**
	 * Devolve a descrição do artigo.
	 * 
	 * @return descrição do artigo
	 */
	public String getDescricao() {
		return descricao;
	}

	/**
	 * Devolve o valor associado ao artigo.
	 * 
	 * @return valor do artigo
	 */
	public double getValor() {
		return valor;
	}

	/**
	 * Devolve a data associada ao artigo.
	 * 
	 * @return data de registo ou criação do artigo
	 */
	public Date getData() {
		return data;
	}


	/**
	 * Altera a descrição do artigo.
	 * 
	 * @param descricao nova descrição do artigo
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	/**
	 * Altera o valor associado ao artigo.
	 * 
	 * @param valor novo valor do artigo
	 */
	public void setValor(double valor) {
		this.valor = valor;
	}

	/**
	 * Altera a data associada ao artigo.
	 * 
	 * @param data nova data do artigo
	 */
	public void setData(Date data) {
		this.data = data;
	}

	// metodos
	
	/**
	 * Valida os dados principais do artigo.
	 * 
	 * Um artigo é considerado válido quando possui uma descrição não nula,
	 * não vazia, e um valor superior a zero.
	 * 
	 * @return true se os dados do artigo forem válidos; false caso contrário
	 */
	public boolean validarDados() {
		return descricao != null && !descricao.isBlank() && valor > 0;
	}
	
}
