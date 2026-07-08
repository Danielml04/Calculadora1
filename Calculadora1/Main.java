import javax.swing.JOptionPane;
public class Main {
  public static void main(String[] args) {
      double v1 = 0, v2 = 0, resultado = 0;
      int opcao = 0;
      boolean operacaoValida = true;
      try {
          String input1 = JOptionPane.showInputDialog("Primeiro número:");
          if (input1 == null) return;
          v1 = Double.parseDouble(input1);
          String input2 = JOptionPane.showInputDialog("Segundo número:");
          if (input2 == null) return;
          v2 = Double.parseDouble(input2);
          String menu = "Digite o número do operador:\n"
                      + "1 - Soma (+)\n"
                      + "2 - Subtração (-)\n"
                      + "3 - Multiplicação (x)\n"
                      + "4 - Divisão (÷)";
          String inputOpcao = JOptionPane.showInputDialog(menu);
          if (inputOpcao == null) return;
          opcao = Integer.parseInt(inputOpcao);
          switch (opcao) {
              case 1:
                  resultado = v1 + v2;
                  break;
              case 2:
                  resultado = v1 - v2;
                  break;
              case 3:
                  resultado = v1 * v2;
                  break;
              case 4:
                  if (v2 != 0) {
                      resultado = v1 / v2;
                  } else {
                      JOptionPane.showMessageDialog(null, "Nada por nada já basta você.", "Erro", JOptionPane.ERROR_MESSAGE);
                      operacaoValida = false;
                  }
                  break;
              default:
                  JOptionPane.showMessageDialog(null, "Opção inválida!", "Erro", JOptionPane.WARNING_MESSAGE);
                  operacaoValida = false;
                  break;
          }
          if (operacaoValida) {
              JOptionPane.showMessageDialog(null, "O resultado é: " + resultado, "Resultado", JOptionPane.INFORMATION_MESSAGE);
          }
      } catch (NumberFormatException e) {
          JOptionPane.showMessageDialog(null, "Apenas números válidos!", "Erro de Digitação", JOptionPane.ERROR_MESSAGE);
      }
  }
}
