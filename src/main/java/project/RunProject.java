package project;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Date;

/**
 * Executa a aplicação
 * @author grupo 09
 */
public class RunProject {

    /**
     * Inicia a execução da aplicação e/ou de testes scriptados
     *
     * @param args
     * @throws FileNotFoundException
     */
    public static void main(String[] args) throws FileNotFoundException {
        execute();
    }

    /**
     * Uma execução em particular
     *
     * @throws FileNotFoundException
     */
    private static void execute() throws FileNotFoundException {
        PrintWriter writer = new PrintWriter("./out/output.txt");

        CatalogoUtilizadores catalogoUsers = new CatalogoUtilizadores();
        CatalogoLeiloes catalogoLeiloes = new CatalogoLeiloes();
        ServicoNotificacoes notif = new ServicoNotificacoes("console");
        GestorUtilizadores gestorUsers = new GestorUtilizadores(catalogoUsers);
        GestorLeiloes gestorLeiloes = new GestorLeiloes(catalogoLeiloes, notif);
        
        writer.println("=== Sistema de Gestão de Leilões Online ===");
        writer.println();
        
     // --- UC09: Criar utilizadores ---
        writer.println("-- Criar Utilizadores --");
        int idVendedor = gestorUsers.criarUtilizador("João Silva", "joao@email.com", "pass123", PapelUser.VENDEDOR);
        int idComprador1 = gestorUsers.criarUtilizador("Maria Santos", "maria@email.com", "pass456", PapelUser.COMPRADOR);
        int idComprador2 = gestorUsers.criarUtilizador("Rui Costa", "rui@email.com", "pass789", PapelUser.COMPRADOR);
        writer.println("Vendedor criado com id: " + idVendedor);
        writer.println("Comprador 1 criado com id: " + idComprador1);
        writer.println("Comprador 2 criado com id: " + idComprador2);
        writer.println();

        User vendedor = catalogoUsers.obterUtilizador(idVendedor);
        User comprador1 = catalogoUsers.obterUtilizador(idComprador1);
        User comprador2 = catalogoUsers.obterUtilizador(idComprador2);

        // --- UC01: Criar leilão ---
        writer.println("-- Criar Leilão --");
        Artigo artigo = new Artigo("Guitarra vintage", 100.0, new Date());
        Date dataInicio = new Date(System.currentTimeMillis() - 1000); // já começou
        Date dataFim = new Date(System.currentTimeMillis() + 60000);   // termina daqui a 1 min
        int idLeilao = gestorLeiloes.criarLeilao(vendedor, artigo, 100.0, dataInicio, dataFim);
        writer.println("Leilão criado com id: " + idLeilao);
        writer.println();

        // --- UC03: Publicar leilão ---
        writer.println("-- Publicar Leilão --");
        Leilao leilao = catalogoLeiloes.obterLeilao(idLeilao);
        leilao.alterarEstado(EstadoLeilao.ATIVO); // simula publicação e ativação
        writer.println("Leilão " + idLeilao + " está agora: " + leilao.getEstado());
        writer.println();

        // --- UC04: Licitar ---
        writer.println("-- Licitações --");
        int idLic1 = gestorLeiloes.licitar(idLeilao, comprador1, 150.0);
        writer.println("Licitação de Maria (150€): " + (idLic1 != -1 ? "aceite (id=" + idLic1 + ")" : "rejeitada"));

        int idLic2 = gestorLeiloes.licitar(idLeilao, comprador2, 120.0); // valor inferior, deve ser rejeitada
        writer.println("Licitação de Rui (120€): " + (idLic2 != -1 ? "aceite (id=" + idLic2 + ")" : "rejeitada - valor insuficiente"));

        int idLic3 = gestorLeiloes.licitar(idLeilao, comprador2, 200.0);
        writer.println("Licitação de Rui (200€): " + (idLic3 != -1 ? "aceite (id=" + idLic3 + ")" : "rejeitada"));
        writer.println();

        // --- UC05: Encerrar leilão (forçamos dataFim) ---
        writer.println("-- Encerrar Leilão --");
        leilao.alterarEstado(EstadoLeilao.ATIVO); // garantir estado
        
        Venda venda = leilao.encerrar(new Date(leilao.getDataFim().getTime() + 1000));
        if (venda != null) {
            writer.println("Leilão encerrado com vencedor: " + venda.getCompradorVencedor().getNome());
            writer.println("Valor final: " + venda.getValorFinal() + "€");
        } else {
            writer.println("Leilão encerrado sem vencedor.");
        }
        writer.println();

        // --- UC06: Notificações ---
        writer.println("-- Notificações --");
        if (venda != null) {
            notif.notificarVendedor(venda.getVendedor(), venda.getCompradorVencedor(), venda.getValorFinal());
            notif.notificarComprador(venda.getCompradorVencedor(), venda.getVendedor(), venda.getValorFinal());
            writer.println("Notificações enviadas.");
        }
        writer.println();

        // --- UC08: Arquivar leilão ---
        writer.println("-- Arquivar Leilão --");
        gestorLeiloes.arquivarLeilao(idLeilao);
        writer.println("Estado final do leilão: " + leilao.getEstado());

        writer.println();
        writer.println("=== Fim do cenário ===");

        writer.close();
        
        System.out.println("Cenário executado. Ver ./out/output.txt");
    };
}
