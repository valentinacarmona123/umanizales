package utils;
import javax.swing.*;

public class Utility4 {
    public static int[] readNumbers(int count) {
        int[] numbers = new int[count];
        for (int i = 0; i < count; i++) {
            String input = JOptionPane.showInputDialog("Ingrese el número " + (i + 1) + ":");
            try {
                numbers[i] = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número entero válido.");
                i--; // Reintentar esta entrada
            }
        }
        return numbers;
    }

    public static String findNumbersEndingWithFour(int[] numbers) {
        StringBuilder result = new StringBuilder("Números que terminan en 4:\n");
        boolean found = false;
        
        for (int i = 0; i < numbers.length; i++) {
            if (Math.abs(numbers[i] % 10) == 4) {  // Usamos valor absoluto para manejar números negativos
                result.append("Número ").append(numbers[i])
                      .append(" en la posición ").append(i + 1).append("\n");
                found = true;
            }
        }
        
        if (!found) {
            result.append("No se encontraron números que terminen en 4.");
        }
        
        return result.toString();
    }
}
