package project;

import java.util.HashMap;
import java.util.Map;

/**
 * Representa o catálogo de utilizadores registados no sistema.
 * 
 * Esta classe funciona como um repositório em memória, guardando os utilizadores
 * através de um mapa onde a chave é o identificador único de cada utilizador.
 * Permite adicionar utilizadores, obter utilizadores pelo seu id, procurar por
 * email e verificar se um email ainda não está registado.
 */
public class CatalogoUtilizadores {
	private Map<Integer, User> utilizadores;

	/**
	 * Cria um novo catálogo de utilizadores vazio.
	 * 
	 * O catálogo utiliza um HashMap para associar cada utilizador ao seu
	 * identificador único.
	 */
	public CatalogoUtilizadores() {
		this.utilizadores = new HashMap<>();
	}
	
	/**
	 * Adiciona um utilizador ao catálogo.
	 * 
	 * O utilizador é guardado usando o seu identificador único como chave.
	 * 
	 * @param user utilizador a adicionar ao catálogo
	 */
	public void adicionar(User user) {
		utilizadores.put(user.getId(), user);
	}
	
	/**
	 * Obtém um utilizador através do seu identificador.
	 * 
	 * @param id identificador do utilizador a procurar
	 * @return o utilizador correspondente ao identificador indicado, ou null caso não exista
	 */
	public User obterUtilizador(int id) {
		return utilizadores.get(id);
	}
	
	/**
	 * Procura um utilizador através do seu endereço de email.
	 * 
	 * O método percorre todos os utilizadores registados no catálogo e devolve
	 * aquele cujo email corresponde ao email indicado.
	 * 
	 * @param email endereço de email a procurar
	 * @return o utilizador com o email indicado, ou null caso não exista
	 */
	public User procurarPorEmail(String email) {
		for (User u : utilizadores.values()) {
			if (u.getEmail().equals(email)) {
				return u;
			}
		}
		return null;
	}
	
	/**
	 * Verifica se um endereço de email ainda não está associado a nenhum utilizador.
	 * 
	 * Esta validação é utilizada no processo de registo para impedir a existência
	 * de utilizadores com emails repetidos.
	 * 
	 * @param email endereço de email a verificar
	 * @return true se o email ainda não estiver registado; false caso contrário
	 */
	public boolean verificarEmailUnico(String email) {
		return procurarPorEmail(email) == null;
	}
}
