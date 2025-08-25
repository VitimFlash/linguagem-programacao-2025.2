import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
       String nome,classificacao;
       float altura,peso, imc;

       System.out.println("Qual o nome do paciente?");
       nome = entrada.next();
       System.out.println("\nQual o peso do paciente?");
       peso = entrada.nextFloat();
       System.out.println("\nQual a altura do pacente?");
       altura = entrada.nextFloat();
       imc = peso/(altura*altura);

       if (imc < 18.5f){
           classificacao = "abaixo do peso";
        }
       else if (imc >= 18.5f && imc < 25.0f){
           classificacao = "peso normal";
       }
       else if (imc >= 25.0f && imc < 30.0f) {
           classificacao = "acima do peso";
       }
       else{
           classificacao = "obesidade";
       }

       System.out.println("O Paciente " + nome + " tem IMC = "+ imc + " e está classsificado como "+ classificacao);
    }
}