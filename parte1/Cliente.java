// Cliente — trabalha apenas com interfaces, nunca instancia classes concretas diretamente
public class Cliente {

    private final Personagem personagem;
    private final Arma arma;

    // Recebe a fábrica via injeção de dependência
    public Cliente(TemaFactory factory) {
        this.personagem = factory.criarPersonagem();
        this.arma = factory.criarArma();
    }

    public void jogar() {
        personagem.exibirInfo();
        arma.exibirInfo();
        personagem.atacar();
        arma.usar();
        arma.guardar();
    }
}
