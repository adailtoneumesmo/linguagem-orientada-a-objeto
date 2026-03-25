public class Principal {
    public static void main(String[] args) {

        Produto2 p1 = new Produto2();
        p1.nome = "Produto Sem Nome";
        p1.preco = 0.0;

        Produto2 p2 = new Produto2("Notebook", 3500.00);
        Produto2 p3 = new Produto2("Mouse", 89.90);

        p1.exibirDados();
        p2.exibirDados();
        p3.exibirDados();

        Produto2.exibirQuantidadeTotal();
    }
}