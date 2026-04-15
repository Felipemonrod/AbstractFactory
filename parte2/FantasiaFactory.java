// Fábrica concreta: cria produtos compatíveis do tema Fantasia
public class FantasiaFactory implements TemaFactory {

    @Override
    public Personagem criarPersonagem() {
        return new Mago();
    }

    @Override
    public Arma criarArma() {
        return new Cajado();
    }

    @Override
    public Transporte criarTransporte() {
        return new Grifo();
    }
}
