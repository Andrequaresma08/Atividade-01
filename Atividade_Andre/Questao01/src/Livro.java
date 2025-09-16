public class Livro {
    String titulo;
    String autor;
    double preco;

    void exibirInfo() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Preço: R$ " + preco);
    }

    void aplicarDesconto(double percentual) {
        preco -= preco * (percentual / 100);
    }
}
