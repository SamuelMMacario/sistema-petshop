public abstract class Servicos {
    protected String nomeServico;
    protected String descricao;
    protected double preco;

    public Servicos(String nomeServico, String descricao, double preco) {
        this.nomeServico = nomeServico;
        this.descricao = descricao;
        this.preco = preco;
    }

    public double getPreco() {
        return preco;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getNomeServico() {
        return nomeServico;
    }

    public double calcularPreco() {
        return preco;
    }

    public abstract void executar();

    @Override
    public String toString() {
        return nomeServico + " - " + descricao + " (R$ " + String.format("%.2f", preco) + ")";
    }
}