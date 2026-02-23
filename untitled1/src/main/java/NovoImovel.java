public class NovoImovel extends Imovel {
    private double adicional;


    public NovoImovel(String endereco, double precoBase, double adicional) {
        super(endereco, precoBase);
        this.adicional = adicional;
    }

    public double getAdicional() { return adicional; }
    public void setAdicional(double adicional) { this.adicional = adicional; }


    public void imprimirAdicional() {
        System.out.println("Valor adicional: R$ " + adicional);
    }


    @Override
    public double calcularPrecoFinal() {
        return preco + adicional;
    }
}