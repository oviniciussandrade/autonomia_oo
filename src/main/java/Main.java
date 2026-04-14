
import javax.swing.JOptionPane;
import model.Veiculo;

public class Main {

    public static void main(String[] args) {
        Veiculo tril = new Veiculo();

        tril.setDistancia(Double.parseDouble(JOptionPane.showInputDialog("Informe quantos KM você percorreu: ")));
        tril.setLitros(Double.parseDouble(JOptionPane.showInputDialog("Informe quantos litros foram consumidos: ")));

        if (tril.getConsumo() > 12) {
            JOptionPane.showMessageDialog(null, "Seu consumo foi de " + tril.getConsumo() + " KM/L \n Seu veiculo teve um excelente consumo! ");

        } else if (tril.getConsumo() > 9 && tril.getConsumo() < 12) {
            JOptionPane.showMessageDialog(null, "Seu consumo foi de " + tril.getConsumo() + " KM/l \n Seu veiculo teve um consumo de médio desempenho.");

        } else {
            JOptionPane.showMessageDialog(null, "Seu consumo foi de " + tril.getConsumo() + " KM/L \n Seu veiculo teve um consumo ruim.");
            //teste
        }
    }
}
