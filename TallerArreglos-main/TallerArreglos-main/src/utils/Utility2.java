
package utils;
import javax.swing.*;

public class Utility2 {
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

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        if (number == 2) {
            return true;
        }
        if (number % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= number; i += 2) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static int findLargestPrimePosition(int[] numbers) {
        int maxPrimeIndex = -1;
        int maxPrime = Integer.MIN_VALUE;

        for (int i = 0; i < numbers.length; i++) {
            if (isPrime(numbers[i]) && numbers[i] > maxPrime) {
                maxPrime = numbers[i];
                maxPrimeIndex = i;
            }
        }
        return maxPrimeIndex;
    }
}
