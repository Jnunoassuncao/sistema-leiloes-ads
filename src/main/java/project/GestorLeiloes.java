package project;

import java.util.Date;


/**
 * Gere as operações principais relacionadas com leilões.
 * 
 * Esta classe pertence à camada de negócio e coordena a criação, publicação,
 * licitação, encerramento e arquivamento de leilões. Para isso, utiliza o
 * catálogo de leilões e o serviço de notificações.
 */
public class GestorLeiloes {
	
	private CatalogoLeiloes catalogo;
	private ServicoNotificacoes servicoNotif;
	
	/**
	 * Cria um gestor de leilões associado a um catálogo de leilões e a um serviço
	 * de notificações.
	 * 
	 * @param catalogo catálogo onde os leilões são armazenados
	 * @param servicoNotif serviço responsável pelo envio de notificações
	 */
	public GestorLeiloes(CatalogoLeiloes catalogo, ServicoNotificacoes servicoNotif) {
		this.catalogo = catalogo;
		this.servicoNotif = servicoNotif;
	}
	
	
	/**
	 * Cria um novo leilão com os dados indicados.
	 * 
	 * O método instancia um novo leilão no estado CONFIGURADO e valida os seus
	 * dados antes de o adicionar ao catálogo. Caso os dados sejam inválidos,
	 * o leilão não é guardado.
	 * 
	 * @param vendedor utilizador responsável pela venda do artigo
	 * @param artigo artigo que será leiloado
	 * @param licitacaoInicial valor inicial mínimo da licitação
	 * @param dataInicio data de início do leilão
	 * @param dataFim data de fim do leilão
	 * @return identificador do leilão criado, ou -1 se os dados forem inválidos
	 */
	public int criarLeilao(User vendedor, Artigo artigo, double licitacaoInicial, Date dataInicio, Date dataFim) {
		Leilao leilao = new Leilao(EstadoLeilao.CONFIGURADO, dataInicio, dataFim, licitacaoInicial, artigo, vendedor);
		
		if (!leilao.verificarDados()) {
			return -1;
		}
		
		catalogo.adicionar(leilao);
		return leilao.getId();
		
	}
	
	/**
	 * Publica um leilão existente.
	 * 
	 * O método procura o leilão no catálogo através do seu identificador e,
	 * caso exista, delega no próprio leilão a alteração do seu estado.
	 * 
	 * @param idLeilao identificador do leilão a publicar
	 */
	public void publicarLeilao(int idLeilao) {
		Leilao leilao = catalogo.obterLeilao(idLeilao);
		if (leilao != null) {
			leilao.publicar();
		}
	}
	
	/**
	 * Regista uma licitação num leilão.
	 * 
	 * O método procura o leilão pelo seu identificador. Caso o leilão exista,
	 * delega no objeto Leilao a validação e o registo da licitação.
	 * 
	 * @param idLeilao identificador do leilão onde será feita a licitação
	 * @param comprador utilizador que pretende licitar
	 * @param valor valor da licitação
	 * @return identificador da licitação criada, ou -1 se a licitação for inválida
	 */
	public int licitar(int idLeilao, User comprador, double valor) {
		Leilao leilao = catalogo.obterLeilao(idLeilao);
		if (leilao == null) {
			return -1;
		}
		return leilao.registarLicitacao(comprador, valor);
	}
	
	/**
	 * Encerra um leilão existente.
	 * 
	 * O método obtém o leilão através do seu identificador e tenta encerrá-lo
	 * usando a data atual. Se o encerramento originar uma venda, são enviadas
	 * notificações ao vendedor e ao comprador vencedor.
	 * 
	 * @param idLeilao identificador do leilão a encerrar
	 * @return venda criada após o encerramento do leilão, ou null caso não exista venda
	 */
	public Venda encerrarLeilao(int idLeilao) {
		Leilao leilao = catalogo.obterLeilao(idLeilao);
		if (leilao == null) {
			return null;
		}
		
		Date agora = new Date();
		Venda venda = leilao.encerrar(agora);
		
		if (venda != null) {
			servicoNotif.notificarVendedor(venda.getVendedor(), venda.getCompradorVencedor(), venda.getValorFinal());
			servicoNotif.notificarComprador(venda.getCompradorVencedor(), venda.getVendedor(), venda.getValorFinal());
			
		}
		
		return venda;
	}
	
	/**
	 * Arquiva um leilão existente.
	 * 
	 * O método delega no catálogo de leilões a procura e o arquivamento do leilão
	 * correspondente ao identificador indicado.
	 * 
	 * @param idLeilao identificador do leilão a arquivar
	 */
	public void arquivarLeilao(int idLeilao) {
		catalogo.arquivarLeilao(idLeilao);
	}
	
}
