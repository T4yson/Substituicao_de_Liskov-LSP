package LSP_SOLUCAO;

// A classe Pedido se torna uma simples entidade de dados.
public class Pedido {
    private final double valorBruto;

    public Pedido(double valorBruto) {
        if (valorBruto < 0) {
            throw new IllegalArgumentException("Valor bruto não pode ser negativo.");
        }
        this.valorBruto = valorBruto;
    }

    // Getters
    public double getValorBruto() {
        return valorBruto;
    }
}