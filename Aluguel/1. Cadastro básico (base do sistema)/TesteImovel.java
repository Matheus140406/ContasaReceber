import java.util.Scanner;

public class TesteImovel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, "UTF-8");
        
        System.out.println("=== Cadastro de Imóvel ===");
        
        System.out.print("Digite o ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Digite o endereço: ");
        String endereco = scanner.nextLine();

        System.out.print("Digite o tipo (casa, apto, sala): ");
        String tipo = scanner.nextLine();

        System.out.print("Digite o valor do aluguel: ");
        double valor = scanner.nextDouble();

        Imovel novoImovel = new Imovel(id, endereco, tipo, valor);

        System.out.println("\nDados do Imóvel Cadastrado:");
        novoImovel.exibirDados();

        scanner.close();
    }
}