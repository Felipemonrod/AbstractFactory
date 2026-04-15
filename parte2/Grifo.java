// Produto concreto: Transporte do tema Fantasia (criatura mitica — meio leao, meio aguia)
public class Grifo implements Transporte {

    @Override
    public void mover() {
        System.out.println("Grifo voa majestosamente pelos ceus do reino magico!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Transporte: Grifo | Tipo: Criatura Magica");
    }
}
