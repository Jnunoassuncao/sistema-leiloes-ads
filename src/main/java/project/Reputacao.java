package project;

/**
 * Representa uma avaliação atribuída após a conclusão de uma venda.
 *
 * Cada reputação possui um identificador único gerado automaticamente,
 * uma classificação numérica entre 1 e 5, e um comentário descritivo.
 */
public class Reputacao {
	
	private int id;
	private int classificacao;
	private String comentario;
	private static int contador = 0;
	
	
	/**
	 * Cria um novo registo de reputação com a classificação e o comentário indicados.
	 *
	 * @param classificacao pontuação atribuída, deve estar entre 1 e 5
	 * @param comentario texto descritivo da avaliação
	 */
	public Reputacao(int classificacao, String comentario) {
		this.id = ++contador;
		this.classificacao = classificacao;
		this.comentario = comentario;
	}

	/** @return identificador único da reputação */
	public int getId() {
		return id;
	}

	/** @return classificação atribuída */
	public int getClassificacao() {
		return classificacao;
	}

	/** @return comentário da avaliação */
	public String getComentario() {
		return comentario;
	}

	/**
	 * Valida se a reputação é válida.
	 *
	 * Uma reputação é válida quando a classificação está entre 1 e 5 inclusive,
	 * e o comentário não é nulo nem está em branco.
	 *
	 * @return true se a reputação for válida; false caso contrário
	 */
	public boolean validar() {
		return classificacao >= 1 && classificacao <= 5 && comentario != null && !comentario.isBlank();
	}

	
	
}
