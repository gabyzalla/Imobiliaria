// Função'record' para armazenar os dados do cálculo do aluguel
public record CalculaAluguel(
        double valorMensalBase,
        double taxasMensais,
        int totalMeses,
        double subTotalAluguel,
        double percentualDesconto,
        double valorDesconto,
        double valorCaucao,
        double valorTotalPagamento
) {
}