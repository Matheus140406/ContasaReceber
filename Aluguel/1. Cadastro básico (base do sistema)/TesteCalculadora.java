import java.math.BigDecimal;
import java.time.LocalDate;

public class TesteCalculadora {
    public static void main(String[] args) {
        System.out.println("Executando Teste de Unidade...");
        
        LocalDate inicio = LocalDate.of(2023, 1, 1);
        LocalDate fim = LocalDate.of(2025, 1, 1);
        BigDecimal valorBase = new BigDecimal("1000.00");
        double indiceTeste = 10.0; // 10%
        
        CalculadoraAluguel.exibirProjecao(inicio, fim, valorBase, indiceTeste, 5);
        System.out.println("\nTeste finalizado. Verifique se os valores acima batem com 1100.00 e 1210.00.");
    }
}