import java.util.Scanner;

public class Teste {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome do inquilino: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o CPF do inquilino: ");
        String cpf = scanner.nextLine();

        System.out.print("Digite o telefone do inquilino: ");
        String telefone = scanner.nextLine();

        inquilino inquilino1 = new inquilino(nome, cpf, telefone);

        System.out.println("\nInformações do Inquilino:");
        System.out.println("Nome: " + inquilino1.getNome());
        System.out.println("CPF: " + inquilino1.getCpf());
        System.out.println("Telefone: " + inquilino1.getTelefone());

        scanner.close();
    }
}
