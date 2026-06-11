package tests;

import static org.junit.Assert.*;
import org.junit.Test;
import project.*;

/**
 * Testes glass-box adicionais à classe Reputacao.
 */
public class ReputacaoTest2 {

    /** Teste glass-box: classificação 2 deve ser válida. */
    @Test
    public void testClassificacao2Valida() {
        Reputacao rep = new Reputacao(2, "Razoável.");
        assertTrue(rep.validar());
    }

    /** Teste glass-box: classificação 3 deve ser válida. */
    @Test
    public void testClassificacao3Valida() {
        Reputacao rep = new Reputacao(3, "Bom.");
        assertTrue(rep.validar());
    }

    /** Teste glass-box: classificação 4 deve ser válida. */
    @Test
    public void testClassificacao4Valida() {
        Reputacao rep = new Reputacao(4, "Muito bom.");
        assertTrue(rep.validar());
    }

    /** Teste glass-box: comentário apenas com espaços deve ser inválido. */
    @Test
    public void testComentarioSoEspacosInvalido() {
        Reputacao rep = new Reputacao(3, "     ");
        assertFalse(rep.validar());
    }

    /** Teste glass-box: classificação negativa deve ser inválida. */
    @Test
    public void testClassificacaoNegativaInvalida() {
        Reputacao rep = new Reputacao(-5, "Comentário.");
        assertFalse(rep.validar());
    }
}