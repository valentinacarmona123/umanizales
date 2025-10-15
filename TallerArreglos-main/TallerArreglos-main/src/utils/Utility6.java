package utils;
import javax.swing.*;

public class Utility6 {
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

    public static int calculateAverage(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return 0;
        }
        
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        
        return sum / numbers.length;
    }

    public static boolean isAverageInArray(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return false;
        }
        
        int average = calculateAverage(numbers);
        
        for (int number : numbers) {
            if (number == average) {
                return true;
            }
        }
        
        return false;
    }
}
