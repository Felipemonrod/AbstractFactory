// Produto concreto: Transporte do tema Futurista
public class NaveEspacial implements Transporte {

    @Override
    public void mover() {
        System.out.println("Nave Espacial acelera pela galaxia em warp speed!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Transporte: Nave Espacial | Tipo: Veiculo Espacial");
    }
}
