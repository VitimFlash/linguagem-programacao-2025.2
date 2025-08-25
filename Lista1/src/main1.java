import java.util.Scanner;

public class main1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String produto;
        int quantidade, pagamento;
        float preco,subTotal;

        System.out.println("Qual o produto comprado?");
        produto = entrada.next();
        System.out.println("\nQuantos produtos serão levados?");
        quantidade = entrada.nextInt();
        System.out.println("\nQual o preço do produto?");
        preco = entrada.nextFloat();
        System.out.println("\nQual a forma de pagamento?\n1=Pix\n2=Cartão\n3=Boleto");
        pagamento = entrada.nextInt();
        subTotal = quantidade * preco;
        float desconto = 0;


        if(subTotal >= 100 && subTotal < 300){
            desconto = subTotal - subTotal* 0.05f;
        }
        else if (subTotal >= 300){
            desconto = subTotal - subTotal* 0.1f;
        }
        if (pagamento == 1){
            subTotal = subTotal - subTotal* 0.02f;
        }
        else if (pagamento == 2){
            subTotal = subTotal + subTotal* 0.015f;
        }
        System.out.println("\nO produto "+ produto + " foi comprado "+ quantidade +
                " unidades custando um valor total de "+ subTotal + " com um desconto fica "
                + desconto + " optou pela forma de pagamento " + pagamento );
    }
}
