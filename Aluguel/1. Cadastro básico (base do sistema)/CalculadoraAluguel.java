import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class CalculadoraAluguel {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try {
            System.out.println("--- Cadastro de Contrato de Aluguel ---");
            
            System.out.print("Data de início (dd/mm/aaaa): ");
            LocalDate inicio = LocalDate.parse(scanner.nextLine(), fmt);

            System.out.print("Data de término (dd/mm/aaaa): ");
            LocalDate fim = LocalDate.parse(scanner.nextLine(), fmt);

            System.out.print("Valor do aluguel inicial (ex: 1500,00): ");
            String valorStr = scanner.nextLine().replace(",", ".");
            BigDecimal valorAtual = new BigDecimal(valorStr);

            System.out.print("Dia do vencimento (ex: 10): ");
            int diaVencimento = Integer.parseInt(scanner.nextLine());

            System.out.print("Índice de reajuste anual em % (ex: 4.5 para IPCA): ");
            double indice = Double.parseDouble(scanner.nextLine());

            System.out.println("\n--- Relatório de Reajustes ---");
            exibirProjecao(inicio, fim, valorAtual, indice, diaVencimento);

        } catch (Exception e) {
            System.err.println("Erro: Certifique-se de digitar os dados no formato correto.");
        } finally {
            scanner.close();
        }
    }

    public static void exibirProjecao(LocalDate inicio, LocalDate fim, BigDecimal valor, double indice, int dia) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        BigDecimal valorAcumulado = valor;
        LocalDate dataReferencia = inicio;

        System.out.println("Valor Original: R$ " + valor + " | Vencimento todo dia: " + dia);
        
        
        while (dataReferencia.plusYears(1).isBefore(fim) || dataReferencia.plusYears(1).isEqual(fim)) {
            dataReferencia = dataReferencia.plusYears(1);
            
            
            BigDecimal fator = BigDecimal.valueOf(1 + (indice / 100));
            valorAcumulado = valorAcumulado.multiply(fator).setScale(2, RoundingMode.HALF_UP);

            System.out.println("A partir de " + dataReferencia.withDayOfMonth(dia).format(fmt) + 
                               ": R$ " + valorAcumulado + " (Reajuste de " + indice + "%)");
        }
    }
}