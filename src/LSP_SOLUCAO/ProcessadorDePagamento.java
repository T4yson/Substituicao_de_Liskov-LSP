package LSP_SOLUCAO;

// Cliente que respeita o LSP.
public class ProcessadorDePagamento {

    // O Processador agora recebe o Pedido e a estratégia para calcular seu valor final.
    public void processar(Pedido pedido, EstrategiaDeFrete estrategia) {
        // Delega o cálculo do valor final para a estratégia fornecida.
        double valorFinal = estrategia.calcularValorFinal(pedido);

        // O Processador pode agora confiar que o valorFinal é o valor final real
        // do pedido, independentemente de a estratégia ser Padrão ou Grátis.

        // A EXPECTATIVA DO CLIENTE sobre a EstratégiaDeFrete é agora:
        // O valor retornado por calcularValorFinal deve ser o preço final correto.
        // As implementações FretePadrao e FreteGratis respeitam este contrato.

        if (valorFinal < pedido.getValorBruto()) {
            // Esta verificação ainda é válida, mas agora NENHUMA estratégia concreta
            // violará o princípio de que o preço final deve ser >= valor bruto.
            throw new IllegalStateException("Erro de contrato: O valor final não pode ser menor que o valor bruto.");
        }

        System.out.printf(
                "Processando Pedido | Valor Bruto: R$%.2f | Valor Final: R$%.2f (Estratégia: %s)%n",
                pedido.getValorBruto(),
                valorFinal,
                estrategia.getClass().getSimpleName()
        );
    }
}