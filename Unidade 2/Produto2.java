public class Produto2 {
    String nome;
    double preco;
    static int quantidadeTotal = 0;

    // Construtor padrão
    public Produto2() {
        quantidadeTotal++;
    }

    // Construtor com parâmetros
    public Produto2(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        quantidadeTotal++;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome + " | Preço: R$ " + preco);
    }

    public static void exibirQuantidadeTotal() {
        System.out.println("Total de produtos cadastrados: " + quantidadeTotal);
    }
}