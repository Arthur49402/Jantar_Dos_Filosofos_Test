import java.util.ArrayList;
import java.util.List;

public class Jantar {
    private List<Garfo> garfos;
    private List<Filosofo> filosofos;
    private boolean iniciado = false;

    public void iniciar() {
        garfos = new ArrayList<>();
        filosofos = new ArrayList<>();

        // Cria 5 garfos
        for (int i = 0; i < 5; i++) {
            garfos.add(new Garfo(i));
        }

        // Cria 5 filósofos, cada um com dois garfos compartilhados
        for (int i = 0; i < 5; i++) {
            Garfo garfoEsquerdo = garfos.get(i);
            Garfo garfoDireito = garfos.get((i + 1) % 5);
            filosofos.add(new Filosofo(i, garfoEsquerdo, garfoDireito));
        }

        iniciado = true;
    }

    public List<Garfo> getGarfos() {
        return garfos;
    }

    public List<Filosofo> getFilosofos() {
        return filosofos;
    }

    public boolean isIniciado() {
        return iniciado;
    }
}
