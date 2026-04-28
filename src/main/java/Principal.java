
import javax.swing.JOptionPane;


public class Principal {

    public static void main(String[] args) {
        double n1,n2;
        n1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro numero: "));
        n2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo numero: "));
        
        if (n1 <= n2){
            JOptionPane.showMessageDialog(null,n1 + "  " + n2 );
        }else 
            JOptionPane.showMessageDialog(null,n2 + "  " + n1 );
    }
}
