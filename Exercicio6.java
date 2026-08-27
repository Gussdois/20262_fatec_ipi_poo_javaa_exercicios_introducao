import java.util.Scanner;
public class Exercicio6 {
    static public void main(String... args){
        //switch/case
        Scanner leitor = new Scanner(System.in);
        System.out.println("Digite o valor de 1 a 7");
        int numero = leitor.nextInt();
        switch(numero){
            default: System.out.println("Opção invalida");
            case 1: System.out.println("Segunda"); break;
            case 2: System.out.println("Terça");break; 
            case 3: System.out.println("Quarta");break;
            case 4: System.out.println("Quinta");break;
            case 5: System.out.println("Sexta");break;
            case 6: System.out.println("Sabado");break;
            case 7: System.out.println("Domingo");
        }
         System.out.println("Até mais");
         leitor.close();
    }
}
