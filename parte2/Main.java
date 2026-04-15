import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Ponto de entrada — tema escolhido pelo usuario via console, sem if/else
public class Main {

    public static void main(String[] args) {

        // Registro de fabricas: chave = nome do tema, valor = fabrica concreta.
        // Para adicionar um novo tema basta registrar aqui — nenhum if/else precisa mudar.
        Map<String, TemaFactory> fabricas = new HashMap<>();
        fabricas.put("medieval",  new MedievalFactory());
        fabricas.put("futurista", new FuturistaFactory());
        fabricas.put("fantasia",  new FantasiaFactory());

        Scanner scanner = new Scanner(System.in);
        System.out.println("Temas disponiveis: " + fabricas.keySet());
        System.out.print("Escolha o tema: ");
        String temaSelecionado = scanner.nextLine().toLowerCase().trim();
        scanner.close();

        TemaFactory factory = fabricas.get(temaSelecionado);

        if (factory == null) {
            System.out.println("Tema invalido! Escolha entre: " + fabricas.keySet());
            return;
        }

        String temaFormatado = temaSelecionado.substring(0, 1).toUpperCase()
                             + temaSelecionado.substring(1);

        System.out.println("\n=== Tema: " + temaFormatado + " ===");
        Cliente cliente = new Cliente(factory);
        cliente.jogar();
    }
}
