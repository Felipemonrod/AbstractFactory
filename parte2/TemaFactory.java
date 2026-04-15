// Abstract Factory — define o contrato para criar famílias de produtos compatíveis
public interface TemaFactory {
    Personagem criarPersonagem();
    Arma criarArma();
    Transporte criarTransporte();
}
