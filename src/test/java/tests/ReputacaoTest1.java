package tests;

import static org.junit.Assert.*;
import org.junit.Test;
import project.*;

/**
 * Testes glass-box à classe Reputacao.
 * Teste ao método validar().
 */
public class ReputacaoTest1 {

    /** Teste glass-box: classificacao < 1. */
    @Test
    public void testRamoClassificacaoNegativa() {
        Reputacao rep = new Reputacao(-1, "Comentário.");
        assertFalse(rep.validar());
    }

    /** Teste glass-box: classificacao == 1 (limite inferior). */
    @Test
    public void testRamoLimiteInferior() {
        Reputacao rep = new Reputacao(1, "Comentário.");
        assertTrue(rep.validar());
    }

    /** Teste glass-box: classificacao == 5 (limite superior). */
    @Test
    public void testRamoLimiteSuperior() {
        Reputacao rep = new Reputacao(5, "Comentário.");
        assertTrue(rep.validar());
    }

    /** Teste glass-box: comentario null. */
    @Test
    public void testRamoComentarioNull() {
        Reputacao rep = new Reputacao(3, null);
        assertFalse(rep.validar());
    }

    /** Teste glass-box: comentario em branco. */
    @Test
    public void testRamoComentarioEmBranco() {
        Reputacao rep = new Reputacao(3, "   ");
        assertFalse(rep.validar());
    }
}