import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String nome;
        float nota1, nota2, nota3, media;
        float peso1, peso2, peso3;

        System.out.println("Qual o nome do aluno?");
        nome = entrada.next();
        System.out.println("\nQual a nota da primeira prova?");
        nota1 = entrada.nextFloat();
        peso1 = nota1;
        System.out.println("\nQual a nota da segunda prova?");
        nota2 = entrada.nextFloat();
        peso2 = nota2;
        System.out.println("\nQual a nota da terceiro prova?");
        nota3 = entrada.nextFloat();
        peso3 = nota3;
        media = (nota1*peso1+nota2*peso2+nota3*peso3)/(peso1+peso2+peso3);
        System.out.println(media);

        if(media < 4.0f){
            System.out.println("\nO aluno "+ nome + " atingiu a média ponderada de "+ media + " e o aluno foi Reprovado!");
        }
        else if (media >= 7.0f) {
            System.out.println("\nO aluno "+ nome + " atingiu a média ponderada de "+ media + " e o aluno foi Aprovado!");
        }
        else if (media >= 4.0f && media < 7.0f) {
            float notaExame, mediaFinal;
            System.out.println("\nQual a nota no Exame?");
            notaExame = entrada.nextFloat();
            mediaFinal = (media + notaExame)/2;
            if (mediaFinal >= 5.0){
                System.out.println("\nO aluno "+ nome + " atingiu a média ponderada de "+ media + " e sua nota mínima no exame é "+ mediaFinal+ " e o aluno foi Aprovado!");
            }
            else {
                System.out.println("\nO aluno "+ nome + " atingiu a média ponderada de "+ media + " e sua nota mínima no exame é "+ mediaFinal+" e o aluno foi Reprovado!");
            }
        }
    }
}
