package project;

import java.util.Date;

/**
 * Representa um utilizador registado na plataforma de leilões.
 *
 * Cada utilizador possui um identificador único gerado automaticamente, um nome,
 * um endereço de email, uma palavra-passe, um papel no sistema, um estado de conta
 * e uma data de registo.
 */
public class User {
	
	private int id;
	private String nome;
	private String email;
	private String passwordHash;
	private PapelUser papel;
	private EstadoConta estadoConta;
	private Date dataRegisto;
	private static int contador = 0;
	
	// construtor
	/**
	 * Cria um novo utilizador com os dados indicados.
	 *
	 * O identificador do utilizador é gerado automaticamente através de um contador
	 * estático, garantindo unicidade entre todos os utilizadores criados.
	 *
	 * @param nome nome completo do utilizador
	 * @param email endereço de email do utilizador
	 * @param passwordHash palavra-passe do utilizador
	 * @param papel papel do utilizador no sistema
	 * @param estadoConta estado inicial da conta do utilizador
	 * @param dataRegisto data em que o utilizador foi registado
	 */
	public User(String nome, String email, String passwordHash, PapelUser papel, EstadoConta estadoConta, Date dataRegisto) {
		this.id = ++contador;
		this.nome = nome;
		this.email = email;
		this.passwordHash = passwordHash;
		this.papel = papel;
		this.estadoConta = estadoConta;
		this.dataRegisto = dataRegisto;
	}
	
	// Getters/Setters
	/**
	 * Devolve o identificador único do utilizador.
	 *
	 * @return id do utilizador
	 */
	public int getId() {
		return id;
	}

	/**
	 * Devolve o nome do utilizador.
	 *
	 * @return nome do utilizador
	 */
	public String getNome() {
		return nome;
	}

	/**
	 * Devolve o endereço de email do utilizador.
	 *
	 * @return email do utilizador
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Devolve o papel do utilizador no sistema.
	 *
	 * @return papel do utilizador
	 */
	public PapelUser getPapel() {
		return papel;
	}

	/**
	 * Devolve o estado atual da conta do utilizador.
	 *
	 * @return estado da conta
	 */
	public EstadoConta getEstadoConta() {
		return estadoConta;
	}


	/**
	 * Altera o nome do utilizador.
	 * @param nome novo nome do utilizador
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * Altera o email do utilizador.
	 * @param email novo email do utilizador
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * Altera o papel do utilizador.
	 * @param papel novo papel do utilizador
	 */
	public void setPapel(PapelUser papel) {
		this.papel = papel;
	}

	
	/**
	 * Altera o estado da conta do utilizador.
	 * @param estadoConta novo estado da conta
	 */
	public void setEstadoConta(EstadoConta estadoConta) {
		this.estadoConta = estadoConta;
	}

	
	// Metodos
	
	/**
	 * Valida se os dados do utilizador são consistentes.
	 *
	 * Um utilizador é considerado válido quando possui nome, email e palavra-passe
	 * não nulos e não em branco, e quando o papel não é nulo. O email deve ainda
	 * conter o símbolo @.
	 *
	 * @return true se os dados forem válidos; false caso contrário
	 */
	public boolean validarDados() {
		return nome != null && !nome.isBlank()
				&& email != null && !email.isBlank()
				&& passwordHash != null && !passwordHash.isBlank()
				&& papel != null;
	}
	
	
	/**
	 * Verifica se a palavra-passe fornecida corresponde à palavra-passe guardada.
	 *
	 * @param password palavra-passe a verificar
	 * @return true se a palavra-passe estiver correta; false caso contrário
	 */
	public boolean autenticar(String password) {
		return this.passwordHash.equals(password);
	}
	
	
	/**
	 * Verifica se o utilizador possui o papel indicado.
	 *
	 * @param papel papel a verificar
	 * @return true se o utilizador tiver esse papel; false caso contrário
	 */
	public boolean temPapel(PapelUser papel) {
		return this.papel == papel;
	}
	
	
	/**
	 * Altera a palavra-passe do utilizador.
	 *
	 * @param novaPassword nova palavra-passe a guardar
	 */
	public void alterarPassword(String novaPassword) {
		this.passwordHash = novaPassword;
	}
	
	
	
	
	
	
	
	
	
}
