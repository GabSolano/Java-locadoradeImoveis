public class VelhoImovel extends Imovel {
    private double desconto;

    public VelhoImovel(String endereco, double precoBase, double desconto) {
        super(endereco, precoBase);
        this.desconto = desconto;
    }

    public double getDesconto() { return desconto; }
    public void setDesconto(double desconto) { this.desconto = desconto; }

    public void imprimirDesconto() {
        System.out.println("Valor do desconto: R$ " + desconto);
    }

    @Override
    public double calcularPrecoFinal() {
        return preco - desconto;
    }
}