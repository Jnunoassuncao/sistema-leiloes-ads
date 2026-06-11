package tests;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import project.*;

/**
 * Testes black-box às reputações.
 */
public class LicitacaoTestReputacoes {

    private Reputacao reputacaoValida;
    private Reputacao reputacaoInvalida;

    @Before
    public void setUp() {
        reputacaoValida = new Reputacao(5, "Excelente vendedor.");
        reputacaoInvalida = new Reputacao(0, "");
    }

    /** Teste black-box: reputação válida deve passar validação. */
    @Test
    public void testReputacaoValidaPassaValidacao() {
        assertTrue(reputacaoValida.validar());
    }

    /** Teste black-box: classificação zero deve ser inválida. */
    @Test
    public void testClassificacaoZeroInvalida() {
        assertFalse(reputacaoInvalida.validar());
    }

    /** Teste black-box: classificação mínima (1) deve ser válida. */
    @Test
    public void testClassificacaoMinimaValida() {
        Reputacao rep = new Reputacao(1, "Aceitável.");
        assertTrue(rep.validar());
    }

    /** Teste black-box: classificação máxima (5) deve ser válida. */
    @Test
    public void testClassificacaoMaximaValida() {
        Reputacao rep = new Reputacao(5, "Perfeito.");
        assertTrue(rep.validar());
    }

    /** Teste black-box: classificação acima de 5 deve ser inválida. */
    @Test
    public void testClassificacaoAcimaMaximoInvalida() {
        Reputacao rep = new Reputacao(6, "Comentário.");
        assertFalse(rep.validar());
    }

    /** Teste black-box: comentário vazio deve ser inválido. */
    @Test
    public void testComentarioVazioInvalido() {
        Reputacao rep = new Reputacao(4, "");
        assertFalse(rep.validar());
    }
}