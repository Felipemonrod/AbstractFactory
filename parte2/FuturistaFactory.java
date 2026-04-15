// Fábrica concreta: cria produtos compatíveis do tema Futurista
public class FuturistaFactory implements TemaFactory {

    @Override
    public Personagem criarPersonagem() {
        return new Androide();
    }

    @Override
    public Arma criarArma() {
        return new Laser();
    }

    @Override
    public Transporte criarTransporte() {
        return new NaveEspacial();
    }
}
