public class ProjetoLivraria {
    public static void main(String[] args) {
        // 1) Instanciação de dois objetos
        Livro livro1 = new Livro();
        Livro livro2 = new Livro();

        // 2) Alteração dos atributos
        livro1.titulo = "Dom Casmurro";
        livro1.autor = "Machado de Assis";
        livro1.preco = 50.0;

        livro2.titulo = "O Pequeno Príncipe";
        livro2.autor = "Antoine de Saint-Exupéry";
        livro2.preco = 35.0;

        // 3) Impressão dos atributos
        System.out.println("=== Livro 1 ===");
        livro1.exibirInfo();

        System.out.println("\n=== Livro 2 ===");
        livro2.exibirInfo();

        // 4) Invocação dos métodos
        System.out.println("\nAplicando desconto no Livro 1...");
        livro1.aplicarDesconto(10);
        livro1.exibirInfo();
    }
}
