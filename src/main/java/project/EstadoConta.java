package project;

/**
 * Representa os possíveis estados de uma conta de utilizador no sistema.
 * 
 * Este enumerado permite identificar se uma conta está ativa, suspensa ou inativa,
 * informação que pode ser utilizada pela camada de negócio para controlar o acesso
 * às funcionalidades da aplicação.
 */
public enum EstadoConta {
	
	/**
	 * Conta ativa, podendo o utilizador utilizar normalmente o sistema.
	 */
	ATIVA, 
	
	/**
	 * Conta suspensa, indicando que o utilizador está temporariamente impedido
	 * de utilizar determinadas funcionalidades.
	 */
	SUSPENSA, 
	
	/**
	 * Conta inativa, indicando que o utilizador já não se encontra ativo no sistema.
	 */
	INATIVA
}
