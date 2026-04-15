// Produto concreto: Arma do tema Fantasia (compativel apenas com Mago)
public class Cajado implements Arma {

    @Override
    public void usar() {
        System.out.println("Cajado canaliza energia magica e dispara um raio de luz!");
    }

    @Override
    public void guardar() {
        System.out.println("Mago guarda Cajado.");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Arma: Cajado | Tipo: Magia");
    }
}
