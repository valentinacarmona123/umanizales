package arrays_exercises;
import utils.Utility2;
import javax.swing.*;

public class Exercise2 {
    public static void execute() {
        final int CANTIDAD_NUMEROS = 10;
        
        // Leer los 10 números
        int[] numeros = Utility2.readNumbers(CANTIDAD_NUMEROS);
        
        // Encontrar la posición del número primo más grande
        int posicionPrimoMayor = Utility2.findLargestPrimePosition(numeros);
        
        // Mostrar el resultado
        if (posicionPrimoMayor != -1) {
            JOptionPane.showMessageDialog(null, 
                "El número primo más grande es: " + numeros[posicionPrimoMayor] + 
                "\n Se encuentra en la posición: " + (posicionPrimoMayor + 1));
        } else {
            JOptionPane.showMessageDialog(null, "No se encontraron números primos en la lista.");
        }
    }
}
