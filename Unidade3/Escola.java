package Unidade3;

public class Escola {
    
    public static void main (String[] args) {

        Aluno aluno1 = new Aluno("Adailton", 12123, 7.8);
        Aluno aluno2 = new Aluno("Kaio", 12124, 5.7);
        aluno1.setNota(7.8);
        aluno2.setNota(5.7);

        aluno1.exibirInformacoes();
        aluno2.exibirInformacoes();

        System.out.println("---------------------------------------------------");

        Avaliacao aluno3 = new AlunoGraduacao("Alex", 12125, 5.7);
        Avaliacao aluno4 = new AlunoPosGraduacao("Maria", 12126, 8.5); 

        System.out.println(aluno3.calcularMedia());
        System.out.println(aluno4.calcularMedia());

        }
}
