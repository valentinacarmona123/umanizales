package utils;
import javax.swing.*;

public class Utility1 {
    
    public static int findLargestNumberPosition(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return -1;
        }
        
        int maxIndex = 0;
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > numbers[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }
    
    public static int[] readNumbers(int count) {
        int[] numbers = new int[count];
        for (int i = 0; i < count; i++) {
            String input = JOptionPane.showInputDialog("Ingrese el número " + (i + 1) + ":");
            try {
                numbers[i] = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número entero válido.");
                i--; // Decrement i to retry this input
            }
        }
        return numbers;
    }
}