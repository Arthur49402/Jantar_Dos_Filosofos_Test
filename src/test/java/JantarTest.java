import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class JantarTest {

    private Jantar jantar;

    @BeforeEach
    void setUp() {
        jantar = new Jantar();
    }

    @Test
    void testConfiguracaoInicialDoJantar() {
        jantar.iniciar();

        assertNotNull(jantar.getFilosofos(), "A lista de filósofos não deve ser nula.");
        assertEquals(5, jantar.getFilosofos().size(), "Devem existir exatamente 5 filósofos.");

        assertNotNull(jantar.getGarfos(), "A lista de garfos não deve ser nula.");
        assertEquals(5, jantar.getGarfos().size(), "Devem existir exatamente 5 garfos.");

        for (Filosofo f : jantar.getFilosofos()) {
            assertNotNull(f.getGarfoEsquerdo(), "O filósofo deve ter um garfo à esquerda.");
            assertNotNull(f.getGarfoDireito(), "O filósofo deve ter um garfo à direita.");
            assertNotEquals(f.getGarfoEsquerdo(), f.getGarfoDireito(),
                    "O mesmo garfo não pode estar em ambos os lados do filósofo.");
        }

        // falha intencional
        assertSame(jantar.getGarfos().get(0), jantar.getFilosofos().get(0).getGarfoDireito(),
                "Falha proposital: o garfo 0 não deve estar à direita do filósofo 0.");

        assertTrue(jantar.isIniciado(), "O jantar deve estar marcado como iniciado.");
    }
}
