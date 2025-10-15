
package utils;
import javax.swing.*;

public class Utility7 {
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

    public static int sumDigits(int number) {
        int sum = 0;
        number = Math.abs(number); // Para manejar números negativos
        
        while (number > 0) {
            sum += number % 10; // Obtener el último dígito
            number /= 10;       // Eliminar el último dígito
        }
        
        return sum;
    }

    public static int findPositionOfMaxDigitSum(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return -1;
        }
        
        int maxSum = -1;
        int position = -1;
        
        for (int i = 0; i < numbers.length; i++) {
            int currentSum = sumDigits(numbers[i]);
            if (currentSum > maxSum) {
                maxSum = currentSum;
                position = i;
            }
        }
        
        return position;
    }
}
