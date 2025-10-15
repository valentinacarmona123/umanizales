package utils;
import javax.swing.*;

public class Utility5 {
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

    public static int[] findMaxAndCount(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return new int[]{0, 0};
        }
        
        int max = numbers[0];
        int count = 1;
        
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                count = 1;
            } else if (numbers[i] == max) {
                count++;
            }
        }
        
        return new int[]{max, count};
    }
}
