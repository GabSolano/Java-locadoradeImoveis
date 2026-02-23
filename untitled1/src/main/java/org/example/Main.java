public class Main {
    public static void main(String[] args) {

        NovoImovel imovelNovo = new NovoImovel("Rua Nova, 10", 300000.0, 50000.0);
        VelhoImovel imovelVelho = new VelhoImovel("Rua Antiga, 99", 300000.0, 40000.0);

        System.out.println("--- Imóvel Novo ---");
        System.out.println("Endereço: " + imovelNovo.getEndereco());
        imovelNovo.imprimirAdicional();
        System.out.println("Preço Final: R$ " + imovelNovo.calcularPrecoFinal());

        System.out.println("\n--- Imóvel Velho ---");
        System.out.println("Endereço: " + imovelVelho.getEndereco());
        imovelVelho.imprimirDesconto();
        System.out.println("Preço Final: R$ " + imovelVelho.calcularPrecoFinal());
    }
}