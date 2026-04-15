// Cliente — trabalha apenas com interfaces, nunca instancia classes concretas diretamente
public class Cliente {

    private final Personagem personagem;
    private final Arma arma;
    private final Transporte transporte;

    // Recebe a fábrica via injeção de dependência
    public Cliente(TemaFactory factory) {
        this.personagem = factory.criarPersonagem();
        this.arma = factory.criarArma();
        this.transporte = factory.criarTransporte();
    }

    public void jogar() {
        personagem.exibirInfo();
        arma.exibirInfo();
        transporte.exibirInfo();
        personagem.atacar();
        arma.usar();
        transporte.mover();
        arma.guardar();
    }
}
