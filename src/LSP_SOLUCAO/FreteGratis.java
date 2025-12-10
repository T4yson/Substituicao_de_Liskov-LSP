package LSP_SOLUCAO;

public class FreteGratis implements EstrategiaDeFrete {

    // Implementação da Estratégia de Frete Grátis.
    // O valor final é simplesmente o valor bruto.
    @Override
    public double calcularValorFinal(Pedido pedido) {
        return pedido.getValorBruto();
    }
}