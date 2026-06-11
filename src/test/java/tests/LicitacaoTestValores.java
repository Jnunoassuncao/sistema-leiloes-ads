package tests;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import project.*;
import java.util.Date;

/**
 * Testes black-box aos valores das licitações.
 */
public class LicitacaoTestValores {

    private Leilao leilao;
    private User vendedor;
    private User comprador1;
    private User comprador2;

    @Before
    public void setUp() {
        vendedor = new User("João Silva", "joao@email.com", "pass123", PapelUser.VENDEDOR, EstadoConta.ATIVA, new Date());
        comprador1 = new User("Maria Santos", "maria@email.com", "pass456", PapelUser.COMPRADOR, EstadoConta.ATIVA, new Date());
        comprador2 = new User("Rui Costa", "rui@email.com", "pass789", PapelUser.COMPRADOR, EstadoConta.ATIVA, new Date());
        Artigo artigo = new Artigo("Guitarra", 100.0, new Date());
        Date dataInicio = new Date(System.currentTimeMillis() - 1000);
        Date dataFim = new Date(System.currentTimeMillis() + 60000);
        leilao = new Leilao(EstadoLeilao.ATIVO, dataInicio, dataFim, 100.0, artigo, vendedor);
    }

    /** Teste black-box: licitação válida deve ser aceite. */
    @Test
    public void testLicitacaoValidaAceite() {
        int id = leilao.registarLicitacao(comprador1, 150.0);
        assertTrue(id != -1);
    }

    /** Teste black-box: licitação com valor igual ao mínimo deve ser rejeitada. */
    @Test
    public void testLicitacaoValorIgualRejeitada() {
        int id = leilao.registarLicitacao(comprador1, 100.0);
        assertEquals(-1, id);
    }

    /** Teste black-box: licitação com valor inferior deve ser rejeitada. */
    @Test
    public void testLicitacaoValorInferiorRejeitada() {
        int id = leilao.registarLicitacao(comprador1, 50.0);
        assertEquals(-1, id);
    }

    /** Teste black-box: segunda licitação inferior à primeira deve ser rejeitada. */
    @Test
    public void testSegundaLicitacaoInferiorRejeitada() {
        leilao.registarLicitacao(comprador1, 150.0);
        int id = leilao.registarLicitacao(comprador2, 120.0);
        assertEquals(-1, id);
    }

    /** Teste black-box: licitação em leilão fechado deve ser rejeitada. */
    @Test
    public void testLicitacaoLeilaoFechadoRejeitada() {
        leilao.alterarEstado(EstadoLeilao.FECHADO);
        int id = leilao.registarLicitacao(comprador1, 150.0);
        assertEquals(-1, id);
    }

    /** Teste black-box: melhor licitação deve ser a mais alta. */
    @Test
    public void testMelhorLicitacaoEAMaisAlta() {
        leilao.registarLicitacao(comprador1, 150.0);
        leilao.registarLicitacao(comprador2, 200.0);
        Licitacao melhor = leilao.identificarLicitacaoMaisAlta();
        assertEquals(200.0, melhor.getValor(), 0.01);
    }
}