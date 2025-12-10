package LSP_SOLUCAO;

public class FretePadrao implements EstrategiaDeFrete {
    private final double valorFreteFixo;

    public FretePadrao(double valorFreteFixo) {
        this.valorFreteFixo = valorFreteFixo;
    }

    // Implementação da Estratégia de Frete Padrão.
    // Garante que o valor final é o valor bruto + o frete.
    @Override
    public double calcularValorFinal(Pedido pedido) {
        return pedido.getValorBruto() + this.valorFreteFixo;
    }
}