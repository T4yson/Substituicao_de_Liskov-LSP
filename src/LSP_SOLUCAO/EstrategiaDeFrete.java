package LSP_SOLUCAO;

public interface EstrategiaDeFrete {
    // A interface define o contrato: dado um Pedido,
    // retorne o seu valor final com o frete calculado.
    double calcularValorFinal(Pedido pedido);
}