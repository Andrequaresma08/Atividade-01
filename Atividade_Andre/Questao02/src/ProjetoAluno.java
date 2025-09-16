public class ProjetoAluno {
    public static void main(String[] args) {
       
        Aluno a1 = new Aluno();
        Aluno a2 = new Aluno();

        a1.nome = "Maria";
        a1.matricula = 101;
        a1.notaAv1 = 8.0;
        a1.notaAv2 = 7.5;

        a2.nome = "João";
        a2.matricula = 102;
        a2.notaAv1 = 5.0;
        a2.notaAv2 = 6.0;

        a2.notaAv2 = 7.0;

        System.out.println("=== Dados Aluno 1 ===");
        a1.mostrarDados();
        System.out.println();
        System.out.println("=== Dados Aluno 2 ===");
        a2.mostrarDados();

        System.out.println("\n=== Verificação de Aprovação ===");
        System.out.println("Aluno: " + a1.nome);
        a1.verificarAprovacao();

        System.out.println("\nAluno: " + a2.nome);
        a2.verificarAprovacao();
    }
}
