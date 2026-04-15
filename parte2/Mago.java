// Produto concreto: Personagem do tema Fantasia
public class Mago implements Personagem {

    @Override
    public void atacar() {
        System.out.println("Mago ataca lancando um feitico com seu Cajado!");
    }

    @Override
    public void defender() {
        System.out.println("Mago conjura um escudo magico!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Personagem: Mago | Tema: Fantasia");
    }
}
