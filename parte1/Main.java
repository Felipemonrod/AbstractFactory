// Ponto de entrada — seleciona a fábrica e aciona o cliente
public class Main {

    public static void main(String[] args) {

        System.out.println("=== Tema Medieval ===");
        Cliente clienteMedieval = new Cliente(new MedievalFactory());
        clienteMedieval.jogar();

        System.out.println();

        System.out.println("=== Tema Futurista ===");
        Cliente clienteFuturista = new Cliente(new FuturistaFactory());
        clienteFuturista.jogar();
    }
}
