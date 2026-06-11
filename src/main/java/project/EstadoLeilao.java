package project;

/**
 * Representa os possíveis estados de um leilão no sistema.
 * 
 * Este enumerado é utilizado para controlar o ciclo de vida de um leilão,
 * desde a sua criação/configuração até ao seu encerramento e arquivamento.
 */
public enum EstadoLeilao {

	/**
	 * Estado inicial de um leilão, antes de ser disponibilizado aos utilizadores.
	 */
	CONFIGURADO,

	/**
	 * Estado em que o leilão já foi publicado, mas ainda não se encontra necessariamente ativo.
	 */
	PUBLICADO,

	/**
	 * Estado em que o leilão está ativo e pode receber licitações.
	 */
	ATIVO,

	/**
	 * Estado em que o leilão terminou e já não aceita novas licitações.
	 */
	FECHADO,

	/**
	 * Estado final em que o leilão fechado é arquivado no sistema.
	 */
	ARQUIVADO
}