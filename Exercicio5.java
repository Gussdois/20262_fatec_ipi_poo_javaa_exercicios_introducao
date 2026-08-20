import javax.swing.JOptionPane;
public class Exercicio5 {
    static public void main(String... args){
        float media = Float.parseFloat(
            JOptionPane.showInputDialog("Digite a média ")
        );
        String situacao;
        if(media >= 6)
            situacao = "Rprovado";
        else if(media >= 4)
            situacao = "Recuperação";
        else
            situacao = "Reprovado";
        JOptionPane.showMessageDialog(
            null,
            "O aluno esta: " + situacao
        );
    }
}
