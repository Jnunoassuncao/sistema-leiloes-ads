package tests;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import project.*;
import java.util.Date;

/**
 * Testes glass-box à classe Leilao.
 * Testam regras de negócio.
 */
public class LeilaoTest {

    private Leilao leilao;
    private User vendedor;
    private User comprador;
    private Artigo artigo;

    @Before
    public void setUp() {
        vendedor = new User("João Silva", "joao@email.com", "pass123", PapelUser.VENDEDOR, EstadoConta.ATIVA, new Date());
        comprador = new User("Maria Santos", "maria@email.com", "pass456", PapelUser.COMPRADOR, EstadoConta.ATIVA, new Date());
        artigo = new Artigo("Guitarra", 100.0, new Date());
        Date dataInicio = new Date(System.currentTimeMillis() - 1000);
        Date dataFim = new Date(System.currentTimeMillis() + 60000);
        leilao = new Leilao(EstadoLeilao.CONFIGURADO, dataInicio, dataFim, 100.0, artigo, vendedor);
    }

    /** Teste glass-box: verificarDados com dados válidos. */
    @Test
    public void testVerificarDadosValidos() {
        assertTrue(leilao.verificarDados());
    }

    /** Teste glass-box: verificarDados sem artigo deve falhar. */
    @Test
    public void testVerificarDadosSemArtigo() {
        Date dataInicio = new Date(System.currentTimeMillis() - 1000);
        Date dataFim = new Date(System.currentTimeMillis() + 60000);
        Leilao l = new Leilao(EstadoLeilao.CONFIGURADO, dataInicio, dataFim, 100.0, null, vendedor);
        assertFalse(l.verificarDados());
    }

    /** Teste glass-box: publicar leilão em estado CONFIGURADO. */
    @Test
    public void testPublicarLeilaoConfigurado() {
        leilao.publicar();
        assertEquals(EstadoLeilao.PUBLICADO, leilao.getEstado());
    }

    /** Teste glass-box: publicar leilão já publicado não muda estado. */
    @Test
    public void testPublicarLeilaoJaPublicado() {
        leilao.publicar();
        leilao.publicar();
        assertEquals(EstadoLeilao.PUBLICADO, leilao.getEstado());
    }

    /** Teste glass-box: encerrar sem licitações retorna null. */
    @Test
    public void testEncerrarSemLicitacoesRetornaNull() {
        leilao.alterarEstado(EstadoLeilao.ATIVO);
        Date dataFimPassada = new Date(leilao.getDataFim().getTime() + 1000);
        Venda venda = leilao.encerrar(dataFimPassada);
        assertNull(venda);
    }

    /** Teste glass-box: encerrar com licitações cria venda. */
    @Test
    public void testEncerrarComLicitacoesCriaVenda() {
        leilao.alterarEstado(EstadoLeilao.ATIVO);
        leilao.registarLicitacao(comprador, 150.0);
        Date dataFimPassada = new Date(leilao.getDataFim().getTime() + 1000);
        Venda venda = leilao.encerrar(dataFimPassada);
        assertNotNull(venda);
        assertEquals(150.0, venda.getValorFinal(), 0.01);
    }

    /** Teste glass-box: arquivar leilão fechado. */
    @Test
    public void testArquivarLeilaoFechado() {
        leilao.alterarEstado(EstadoLeilao.FECHADO);
        leilao.arquivar();
        assertEquals(EstadoLeilao.ARQUIVADO, leilao.getEstado());
    }

    /** Teste glass-box: arquivar leilão não fechado não muda estado. */
    @Test
    public void testArquivarLeilaoNaoFechadoNaoMudaEstado() {
        leilao.alterarEstado(EstadoLeilao.ATIVO);
        leilao.arquivar();
        assertEquals(EstadoLeilao.ATIVO, leilao.getEstado());
    }

    /** Teste glass-box: valorMinimoAceitavel sem licitações é licitacaoInicial. */
    @Test
    public void testValorMinimoSemLicitacoes() {
        assertEquals(100.0, leilao.valorMinimoAceitavel(), 0.01);
    }

    /** Teste glass-box: valorMinimoAceitavel com licitações é o valor mais alto. */
    @Test
    public void testValorMinimoComLicitacoes() {
        leilao.alterarEstado(EstadoLeilao.ATIVO);
        leilao.registarLicitacao(comprador, 150.0);
        assertEquals(150.0, leilao.valorMinimoAceitavel(), 0.01);
    }
}