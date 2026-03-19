
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        int nascimento = Integer.parseInt(JOptionPane.showInputDialog("Qual seu ano de nascimento: "));
        int atual = Integer.parseInt(JOptionPane.showInputDialog("Qual o ano atual: "));
        int idade = atual - nascimento;

        if (nascimento < atual) {
            JOptionPane.showMessageDialog(null, "A sua idade é " + idade);
        } else {

        }
    }
}
