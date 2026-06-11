package project;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Representa um leilão no sistema.
 * 
 * Esta classe contém os dados principais de um leilão, incluindo o artigo
 * leiloado, o vendedor, as datas de início e fim, a licitação inicial,
 * a lista de licitações recebidas e a eventual venda associada.
 * 
 * Também define operações da camada de negócio relacionadas com a validação
 * do leilão, registo de licitações, encerramento e arquivamento.
 */
public class Leilao {
	
	private static int contador = 0;
	
	private int id;
	private EstadoLeilao estado;
	private Date dataInicio;
	private Date dataFim;
	private double licitacaoInicial;
	private Licitacao melhorLicitacao;
	private Artigo artigo;
	private User vendedor;
	private List<Licitacao> licitacoes;
	private boolean semVencedor;
	private Venda venda;
	
	
	/**
	 * Cria um novo leilão com os dados indicados.
	 * 
	 * O identificador do leilão é gerado automaticamente através de um contador
	 * estático. A lista de licitações começa vazia, a melhor licitação começa
	 * sem valor e a venda associada começa como nula.
	 * 
	 * @param estado estado inicial do leilão
	 * @param dataInicio data de início do leilão
	 * @param dataFim data de fim do leilão
	 * @param licitacaoInicial valor inicial mínimo aceite para o leilão
	 * @param artigo artigo que será leiloado
	 * @param vendedor utilizador responsável pela venda do artigo
	 */
	public Leilao(EstadoLeilao estado, Date dataInicio, Date dataFim, double licitacaoInicial,
			Artigo artigo, User vendedor) {
		this.id = ++contador;
		this.estado = estado;
		this.dataInicio = dataInicio;
		this.dataFim = dataFim;
		this.licitacaoInicial = licitacaoInicial;
		this.melhorLicitacao = null;
		this.artigo = artigo;
		this.vendedor = vendedor;
		this.licitacoes = new ArrayList<>();
		this.semVencedor = false;
		this.venda = null;
	}

	/**
	 * Devolve o identificador único do leilão.
	 * 
	 * @return id do leilão
	 */
	public int getId() {
		return id;
	}

	
	/**
	 * Devolve o estado atual do leilão.
	 * 
	 * @return estado atual do leilão
	 */
	public EstadoLeilao getEstado() {
		return estado;
	}


	/**
	 * Devolve a data de início do leilão.
	 * 
	 * @return data de início do leilão
	 */
	public Date getDataInicio() {
		return dataInicio;
	}

	/**
	 * Devolve a data de fim do leilão.
	 * 
	 * @return data de fim do leilão
	 */
	public Date getDataFim() {
		return dataFim;
	}

	/**
	 * Devolve o valor inicial mínimo da licitação.
	 * 
	 * @return valor da licitação inicial
	 */
	public double getLicitacaoInicial() {
		return licitacaoInicial;
	}

	/**
	 * Devolve a melhor licitação registada até ao momento.
	 * 
	 * @return melhor licitação do leilão, ou null se ainda não existirem licitações
	 */
	public Licitacao getMelhorLicitacao() {
		return melhorLicitacao;
	}

	/**
	 * Devolve o artigo associado ao leilão.
	 * 
	 * @return artigo leiloado
	 */
	public Artigo getArtigo() {
		return artigo;
	}

	/**
	 * Devolve o vendedor responsável pelo leilão.
	 * 
	 * @return vendedor do leilão
	 */
	public User getVendedor() {
		return vendedor;
	}

	/**
	 * Devolve a lista de licitações registadas no leilão.
	 * 
	 * @return lista de licitações do leilão
	 */
	public List<Licitacao> getLicitacoes() {
		return licitacoes;
	}
	
	/**
	 * Indica se o leilão foi encerrado sem vencedor.
	 * 
	 * @return true se o leilão não tiver vencedor; false caso contrário
	 */
	public boolean isSemVencedor() {
		return semVencedor;
	}
	
	/**
	 * Devolve a venda associada ao leilão.
	 * 
	 * @return venda associada ao leilão, ou null se ainda não existir venda
	 */
	public Venda getVenda() {
		return venda;
	}


	
	// Metodos
	
	/**
	 * Verifica se os dados principais do leilão são válidos.
	 * 
	 * Um leilão é considerado válido quando possui artigo válido, datas não nulas,
	 * data de fim posterior à data de início, licitação inicial positiva e vendedor
	 * com papel de VENDEDOR.
	 * 
	 * @return true se os dados do leilão forem válidos; false caso contrário
	 */
	public boolean verificarDados() {
		return artigo != null && artigo.validarDados() && dataInicio != null && dataFim != null && dataFim.after(dataInicio) && licitacaoInicial > 0 && vendedor != null && vendedor.temPapel(PapelUser.VENDEDOR);
	}
	
	/**
	 * Publica o leilão caso os seus dados sejam válidos.
	 * 
	 * A publicação apenas ocorre se o leilão estiver no estado CONFIGURADO e se
	 * passar na validação dos seus dados.
	 */
	public void publicar() {
		if (verificarDados() && estado == EstadoLeilao.CONFIGURADO) {
			this.estado = EstadoLeilao.PUBLICADO;
		}
	}
	
	/**
	 * Verifica se o leilão está ativo numa determinada data e hora.
	 * 
	 * Um leilão está ativo quando o seu estado é ATIVO e a data indicada se encontra
	 * entre a data de início e a data de fim do leilão.
	 * 
	 * @param dataHora data e hora a verificar
	 * @return true se o leilão estiver ativo nesse momento; false caso contrário
	 */
	public boolean estaAtivo(Date dataHora) {
		return estado == EstadoLeilao.ATIVO && dataHora.after(dataInicio) && dataHora.before(dataFim);
	}
	
	/**
	 * Calcula o valor mínimo aceitável para uma nova licitação.
	 * 
	 * Caso já exista uma melhor licitação, esse valor passa a ser o mínimo a superar.
	 * Caso contrário, o valor mínimo corresponde à licitação inicial.
	 * 
	 * @return valor mínimo aceitável para a próxima licitação
	 */
	public double valorMinimoAceitavel() {
        if (melhorLicitacao != null) {
            return melhorLicitacao.getValor();
        }
        return licitacaoInicial;
    }

	/**
	 * Valida se um valor de licitação é superior ao valor mínimo aceitável.
	 * 
	 * @param valor valor da licitação a validar
	 * @return true se o valor for superior ao mínimo aceitável; false caso contrário
	 */
    public boolean validarValor(double valor) {
        return valor > valorMinimoAceitavel();
    }
    
    /**
     * Adiciona uma licitação à lista de licitações do leilão.
     * 
     * @param licitacao licitação a adicionar
     */
    public void adicionarLicitacao(Licitacao licitacao) {
        licitacoes.add(licitacao);
    }
    
    /**
     * Atualiza a melhor licitação do leilão.
     * 
     * @param licitacao nova melhor licitação
     */
    public void atualizarMelhorLicitacao(Licitacao licitacao) {
        this.melhorLicitacao = licitacao;
    }
	
    /**
     * Regista uma nova licitação no leilão.
     * 
     * O método verifica se o leilão está ativo no momento atual e se o valor da
     * licitação é válido. Se as condições forem cumpridas, cria uma nova licitação,
     * adiciona-a à lista e atualiza a melhor licitação.
     * 
     * @param comprador utilizador que realiza a licitação
     * @param valor valor da licitação
     * @return identificador da licitação criada, ou -1 caso a licitação seja inválida
     */
    public int registarLicitacao(User comprador, double valor) {
        Date agora = new Date();

        if (!estaAtivo(agora)) {
            return -1;
        }

        if (!validarValor(valor)) {
            return -1;
        }

        Licitacao nova = new Licitacao(valor, agora, comprador);
        adicionarLicitacao(nova);
        atualizarMelhorLicitacao(nova);
        return nova.getId();
    }
	
	/**
	 * Identifica a licitação mais alta registada no leilão.
	 * 
	 * O método percorre a lista de licitações e compara os valores para determinar
	 * qual é a licitação vencedora.
	 * 
	 * @return licitação com o valor mais alto, ou null se não existirem licitações
	 */
	public Licitacao identificarLicitacaoMaisAlta() {
		if (licitacoes.isEmpty()) {
			return null;
		}
		
		Licitacao maisAlta = licitacoes.get(0);
		for (Licitacao l : licitacoes) {
			if (l.getValor() > maisAlta.getValor()) {
				maisAlta = l;
			}
		}
		return maisAlta;
		
	}
	
	/**
	 * Verifica se o leilão pode ser encerrado numa determinada data e hora.
	 * 
	 * O leilão só pode ser encerrado se estiver no estado ATIVO e se a data indicada
	 * não for anterior à data de fim do leilão.
	 * 
	 * @param dataHora data e hora usada para verificar o encerramento
	 * @return true se o leilão puder ser encerrado; false caso contrário
	 */
    public boolean podeEncerrar(Date dataHora) {
        return estado == EstadoLeilao.ATIVO && !dataHora.before(dataFim);
    }
    
    /**
     * Marca o leilão como encerrado sem vencedor.
     */
    public void marcarSemVencedor() {
        this.semVencedor = true;
    }
    
    /**
     * Associa uma venda ao leilão.
     * 
     * @param venda venda resultante do encerramento do leilão
     */
    public void associarVenda(Venda venda) {
        this.venda = venda;
    }
    
    /**
     * Altera o estado atual do leilão.
     * 
     * @param estado novo estado do leilão
     */
    public void alterarEstado(EstadoLeilao estado) {
        this.estado = estado;
    }
	
    /**
     * Encerra o leilão numa determinada data e hora.
     * 
     * Se o leilão não puder ser encerrado, o método devolve null. Caso não existam
     * licitações, o leilão é fechado e marcado como sem vencedor. Caso existam
     * licitações, é identificada a mais alta, criada uma venda e associada ao leilão.
     * 
     * @param dataHora data e hora do encerramento
     * @return venda criada com base na licitação vencedora, ou null se não existir venda
     */
    public Venda encerrar(Date dataHora) {
        if (!podeEncerrar(dataHora)) return null;

        Licitacao vencedora = identificarLicitacaoMaisAlta();

        if (vencedora == null) {
            alterarEstado(EstadoLeilao.FECHADO);
            marcarSemVencedor();
            return null;
        }

        User compradorVencedor = vencedora.obterComprador();
        double valorFinal = vencedora.obterValor();
        alterarEstado(EstadoLeilao.FECHADO);

        Venda novaVenda = new Venda(this, vendedor, compradorVencedor, valorFinal, dataHora);
        associarVenda(novaVenda);
        return novaVenda;
    }
    
	/**
	 * Arquiva o leilão.
	 * 
	 * O leilão apenas passa para o estado ARQUIVADO se já se encontrar no estado
	 * FECHADO.
	 */
	public void arquivar() {
		if (estado == EstadoLeilao.FECHADO) {
			this.estado = EstadoLeilao.ARQUIVADO;
		}
	}

}
