package project;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Representa o catálogo de leilões existente no sistema.
 * 
 * Esta classe funciona como um repositório em memória, guardando os leilões
 * através de um mapa onde a chave é o identificador do leilão. Permite adicionar,
 * consultar, listar leilões ativos e arquivar leilões existentes.
 */
public class CatalogoLeiloes {
	
	private Map<Integer, Leilao> leiloes;

	/**
	 * Cria um novo catálogo de leilões vazio.
	 * 
	 * O catálogo utiliza um HashMap para associar cada leilão ao respetivo
	 * identificador único.
	 */
	public CatalogoLeiloes() {
		this.leiloes = new HashMap<>();
	}
	
	/**
	 * Adiciona um leilão ao catálogo.
	 * 
	 * O leilão é guardado usando o seu identificador como chave.
	 * 
	 * @param leilao leilão a adicionar ao catálogo
	 */
	public void adicionar(Leilao leilao) {
		leiloes.put(leilao.getId(), leilao);
	}
	
	/**
	 * Obtém um leilão através do seu identificador.
	 * 
	 * @param id identificador do leilão a procurar
	 * @return o leilão correspondente ao identificador indicado, ou null caso não exista
	 */
	public Leilao obterLeilao(int id) {
		return leiloes.get(id);
	}
	
	/**
	 * Lista todos os leilões que se encontram no estado ATIVO.
	 * 
	 * O método percorre todos os leilões guardados no catálogo e seleciona apenas
	 * aqueles cujo estado é EstadoLeilao.ATIVO.
	 * 
	 * @return lista de leilões ativos
	 */
	public List<Leilao> listarAtivos(){
		List<Leilao> ativos = new ArrayList<>();
		for (Leilao l : leiloes.values()) {
			if (l.getEstado() == EstadoLeilao.ATIVO) {
				ativos.add(l);
			}
		}
		return ativos;
	}
	
	/**
	 * Arquiva um leilão existente no catálogo.
	 * 
	 * Primeiro procura o leilão pelo identificador indicado. Caso exista, delega
	 * no próprio objeto Leilao a responsabilidade de alterar o seu estado para
	 * arquivado, respeitando as regras definidas nessa classe.
	 * 
	 * @param id identificador do leilão a arquivar
	 */
	public void arquivarLeilao(int id) {
		Leilao l = obterLeilao(id);
		if (l != null) {
			l.arquivar();
		}
	}
	
}
