// Fábrica concreta: cria produtos compatíveis do tema Medieval
public class MedievalFactory implements TemaFactory {

    @Override
    public Personagem criarPersonagem() {
        return new Cavaleiro();
    }

    @Override
    public Arma criarArma() {
        return new Espada();
    }

    @Override
    public Transporte criarTransporte() {
        return new Cavalo();
    }
}
