package project;

import java.util.Date;

/**
 * Gere as operações principais relacionadas com utilizadores.
 * 
 * Esta classe pertence à camada de negócio e coordena a criação, autenticação
 * e validação de utilizadores, recorrendo ao catálogo de utilizadores para
 * armazenar e consultar os dados existentes.
 */
public class GestorUtilizadores {
	
	private CatalogoUtilizadores catalogo;

	/**
	 * Cria um gestor de utilizadores associado a um catálogo de utilizadores.
	 * 
	 * @param catalogo catálogo onde os utilizadores são armazenados e consultados
	 */
	public GestorUtilizadores(CatalogoUtilizadores catalogo) {
		this.catalogo = catalogo;
	}
	
	/**
	 * Cria um novo utilizador no sistema.
	 * 
	 * O método verifica primeiro se o email indicado ainda não existe no catálogo.
	 * Depois cria um utilizador com estado inicial ATIVA e valida os seus dados.
	 * Caso a validação seja bem-sucedida, o utilizador é adicionado ao catálogo.
	 * 
	 * @param nome nome do utilizador
	 * @param email endereço de email do utilizador
	 * @param password palavra-passe do utilizador
	 * @param papel papel do utilizador no sistema
	 * @return identificador do utilizador criado, ou -1 caso o registo seja inválido
	 */
	public int criarUtilizador(String nome, String email, String password, PapelUser papel) {
		
		if (!catalogo.verificarEmailUnico(email)) {
			return -1;
		}
		
		User user = new User(nome, email, password, papel, EstadoConta.ATIVA, new Date());
		
		if (!user.validarDados()) {
			return -1;
		}
		
		catalogo.adicionar(user);
		return user.getId();
		
	}
	
	/**
	 * Autentica um utilizador através do email e da palavra-passe.
	 * 
	 * O método procura o utilizador pelo email e, caso exista, verifica se a
	 * palavra-passe fornecida corresponde à palavra-passe guardada no utilizador.
	 * 
	 * @param email endereço de email do utilizador
	 * @param password palavra-passe fornecida para autenticação
	 * @return utilizador autenticado, ou null caso as credenciais sejam inválidas
	 */
	public User autenticar(String email, String password) {
		User user = catalogo.procurarPorEmail(email);
		if (user != null && user.autenticar(password)) {
			return user;
		}
		return null;
	}
	
	/**
	 * Valida os dados de registo de um utilizador antes da sua criação.
	 * 
	 * A validação confirma se os dados do utilizador são válidos e se o email
	 * ainda não está registado no catálogo.
	 * 
	 * @param dados objeto User com os dados a validar
	 * @return true se os dados forem válidos e o email for único; false caso contrário
	 */
	public boolean validarRegisto(User dados) {
	    return dados.validarDados() && catalogo.verificarEmailUnico(dados.getEmail());
	}
	
}
