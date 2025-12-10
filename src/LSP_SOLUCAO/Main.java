package LSP_SOLUCAO;

public class Main {
    public static void main(String[] args) {
        ProcessadorDePagamento processador = new ProcessadorDePagamento();
        double valorFreteFixo = 15.00;
        double valorPedido = 100.00;

        // 1. Pedido Padrão (usa FretePadrao)
        Pedido pedidoPadrao = new Pedido(valorPedido);
        EstrategiaDeFrete fretePadrao = new FretePadrao(valorFreteFixo);

        // O processador funciona corretamente com FretePadrao
        processador.processar(pedidoPadrao, fretePadrao); // Saída: Valor Final: R$115.00

        // 2. Pedido Promocional (SUBSTITUIÇÃO: usa FreteGratis)
        // O objeto Pedido é o mesmo, mas a EstratégiaDeFrete é substituída.
        Pedido pedidoComFreteGratis = new Pedido(valorPedido);
        EstrategiaDeFrete freteGratis = new FreteGratis();

        // O processador funciona corretamente com FreteGratis, SEM QUEBRAR o contrato
        // e sem precisar de IFs, respeitando o LSP e o OCP.
        processador.processar(pedidoComFreteGratis, freteGratis); // Saída: Valor Final: R$100.00
    }
}