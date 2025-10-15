package utils;
import javax.swing.*;

public class Utility3 {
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

    public static int[] findPrimesInRange(int start, int end, int count) {
        int[] primes = new int[count];
        int found = 0;
        int current = start;
        
        while (found < count && current <= end) {
            if (isPrime(current)) {
                primes[found] = current;
                found++;
            }
            current++;
            
            // Si llegamos al final del rango y no encontramos suficientes primos
            if (current > end && found < count) {
                JOptionPane.showMessageDialog(null, 
                    "Solo se encontraron " + found + " números primos en el rango " + start + " a " + end);
                break;
            }
        }
        return primes;
    }
    
    public static String formatArray(int[] array) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            if (array[i] != 0) { // Solo mostrar números que no sean 0
                sb.append("Posición ").append(i + 1).append(": ").append(array[i]).append("\n");
            }
        }
        return sb.toString();
    }
}
