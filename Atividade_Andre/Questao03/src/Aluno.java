public class Aluno {
  
    String nome;
    int matricula;
    double notaAv1;
    double notaAv2;

  
    void mostrarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nota AV1: " + notaAv1);
        System.out.println("Nota AV2: " + notaAv2);
    }

    
    double calcularMedia() {
        return (notaAv1 + notaAv2) / 2;
    }

    
    void verificarAprovacao() {
        double media = calcularMedia();
        System.out.println("Média: " + media);
        if (media >= 7.0) {
            System.out.println("Situação: Aprovado !");
        } else {
            System.out.println("Situação: Reprovado !");
        }
    }
}
