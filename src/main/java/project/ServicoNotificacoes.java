package project;

/**
 * Responsável pelo envio de notificações aos utilizadores após eventos relevantes.
 *
 * Esta classe é utilizada pelo GestorLeiloes para notificar o vendedor e o
 * comprador vencedor quando um leilão é encerrado com sucesso.
 */
public class ServicoNotificacoes {
	
	private String canal;

	/**
	 * Cria um serviço de notificações associado ao canal indicado.
	 *
	 * @param canal canal de envio das notificações (por exemplo, "console" ou "email")
	 */
	public ServicoNotificacoes(String canal) {
		this.canal = canal;
	}
	
	/**
	 * Notifica o vendedor com os dados do comprador vencedor e o valor final da venda.
	 *
	 * @param vendedor utilizador vendedor a notificar
	 * @param compradorVencedor utilizador comprador que ganhou o leilão
	 * @param valorFinal valor final pelo qual o artigo foi vendido
	 */
	public void notificarVendedor(User vendedor, User compradorVencedor, double valorFinal) {
		System.out.println("[Notificação - Vendedor] " + vendedor.getNome()
        + ": leilão encerrado. Comprador vencedor: " + compradorVencedor.getNome()
        + " | Valor: " + valorFinal);
	}
	
	/**
	 * Notifica o comprador vencedor com os dados do vendedor e o valor final da venda.
	 *
	 * @param compradorVencedor utilizador comprador que ganhou o leilão
	 * @param vendedor utilizador vendedor do artigo
	 * @param valorFinal valor final pelo qual o artigo foi comprado
	 */
	public void notificarComprador(User compradorVencedor, User vendedor,  double valorFinal) {
        System.out.println("[Notificação - Comprador] " + compradorVencedor.getNome()
        + ": ganhou o leilão. Vendedor: " + vendedor.getNome()
        + " | Valor: " + valorFinal);
	}
	
	/**
	 * Regista o envio de uma notificação associada a um leilão.
	 *
	 * @param idLeilao identificador do leilão ao qual a notificação diz respeito
	 * @param timestamp momento em que a notificação foi enviada
	 */
	public void registarEnvio(int idLeilao, String timestamp) {
		System.out.println("[Registo] Notificação enviada para leilão " + idLeilao + " em " + timestamp);
	}
	
	
}
