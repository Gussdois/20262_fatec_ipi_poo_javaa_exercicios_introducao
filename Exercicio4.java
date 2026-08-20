import java.util.Scanner;
public class Exercicio4{
    static public void main(String... Args){
        Scanner leitor = new  Scanner(System.in);
        System.out.println("Diite um numero inteiro");
        int numero = leitor.nextInt();
        // if(numero % 2 == 0)
        //     System.out.println("Numero é par");
        // else
        //     System.out.println("numero é impar");
        System.out.println(numero % 2 == 0 ? "Par" : "Impar");
        leitor.close();
    }
}
