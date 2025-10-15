
package utils;
import javax.swing.*;

public class Utility9 {
    public static int[] readNumbers(int count) {
        int[] numbers = new int[count];
        for (int i = 0; i < count; i++) {
            String input = JOptionPane.showInputDialog("Ingrese el número " + (i + 1) + ":");
            try {
                numbers[i] = Integer.parseInt(input);
                if (numbers[i] < 1) {
                    JOptionPane.showMessageDialog(null, "Por favor ingrese un número entero positivo.");
                    i--; // Reintentar esta entrada
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número entero válido.");
                i--; // Reintentar esta entrada
            }
        }
        return numbers;
    }

    public static String generateSequences(int[] numbers) {
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < numbers.length; i++) {
            result.append("Secuencia para ").append(numbers[i]).append(":\n");
            
            for (int j = 1; j <= numbers[i]; j++) {
                result.append(j);
                if (j < numbers[i]) {
                    result.append(", ");
                }
                // Agregar saltos de línea para números grandes
                if (j % 10 == 0 && j < numbers[i]) {
                    result.append("\n");
                }
            }
            
            if (i < numbers.length - 1) {
                result.append("\n\n");
            }
        }
        
        return result.toString();
    }
}
