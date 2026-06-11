package tests;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import project.*;
import java.util.Date;

/**
 * Testes black-box à classe User.
 */
public class UserTest {

    private User user;

    @Before
    public void setUp() {
        user = new User("João Silva", "joao@email.com", "pass123", PapelUser.VENDEDOR, EstadoConta.ATIVA, new Date());
    }

    /** Teste black-box: dados válidos devem passar validação. */
    @Test
    public void testValidarDadosValidos() {
        assertTrue(user.validarDados());
    }

    /** Teste black-box: autenticação com password correta. */
    @Test
    public void testAutenticarPasswordCorreta() {
        assertTrue(user.autenticar("pass123"));
    }

    /** Teste black-box: autenticação com password errada. */
    @Test
    public void testAutenticarPasswordErrada() {
        assertFalse(user.autenticar("errada"));
    }

    /** Teste black-box: verificar papel correto. */
    @Test
    public void testTemPapelCorreto() {
        assertTrue(user.temPapel(PapelUser.VENDEDOR));
    }

    /** Teste black-box: verificar papel errado. */
    @Test
    public void testTemPapelErrado() {
        assertFalse(user.temPapel(PapelUser.COMPRADOR));
    }

    /** Teste black-box: alterar password. */
    @Test
    public void testAlterarPassword() {
        user.alterarPassword("novaPass");
        assertTrue(user.autenticar("novaPass"));
        assertFalse(user.autenticar("pass123"));
    }
}