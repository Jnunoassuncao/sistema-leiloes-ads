package project;

import java.util.Date;


/**
 * Representa o resultado transacional de um leilão encerrado com vencedor.
 *
 * Uma venda é criada quando um leilão é encerrado e existe pelo menos uma
 * licitação válida. Guarda o valor final, a data de encerramento, o leilão
 * associado, o vendedor e o comprador vencedor.
 */
public class Venda {
	
	private int id;
	private double valorFinal;
	private Date dataVenda;
	private Leilao leilao;
	private User vendedor;
	private User compradorVencedor;
	
	private static int contador = 0;
	

	/**
	 * Cria uma nova venda com os dados do leilão, dos intervenientes e do valor final.
	 *
	 * @param leilao leilão que originou esta venda
	 * @param vendedor utilizador que colocou o artigo à venda
	 * @param compradorVencedor utilizador que ganhou o leilão
	 * @param valorFinal valor da licitação vencedora
	 * @param dataVenda data de encerramento do leilão
	 */
    public Venda(Leilao leilao, User vendedor, User compradorVencedor, double valorFinal, Date dataVenda) {
        this.id = ++contador;
        this.leilao = leilao;
        this.vendedor = vendedor;
        this.compradorVencedor = compradorVencedor;
        this.valorFinal = valorFinal;
        this.dataVenda = dataVenda;
    }

    /** @return identificador único da venda */
	public int getId() {
		return id;
	}

	/** @return valor final da venda */
	public double getValorFinal() {
		return valorFinal;
	}

	/** @return data de encerramento da venda */
	public Date getDataVenda() {
		return dataVenda;
	}

	/** @return leilão que originou esta venda */
	public Leilao getLeilao() {
		return leilao;
	}

	/** @return utilizador vendedor */
	public User getVendedor() {
		return vendedor;
	}

	/** @return utilizador comprador vencedor */
	public User getCompradorVencedor() {
		return compradorVencedor;
	}


	// METODOS
	/**
	 * Devolve o valor final da venda.
	 *
	 * @return valor final da venda
	 */
	public double calcularValorFinal() {
		return valorFinal;
	}
	
	
}
