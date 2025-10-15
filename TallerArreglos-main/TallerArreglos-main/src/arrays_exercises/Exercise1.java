package arrays_exercises;
import utils.Utility1;
import javax.swing.*;

public class Exercise1 {
    public static void execute() {
        final int CANTIDAD_NUMEROS = 10;
        
        // Leer los 10 números
        int[] numeros = Utility1.readNumbers(CANTIDAD_NUMEROS);
        
        // Encontrar la posición del número más grande
        int posicionMayor = Utility1.findLargestNumberPosition(numeros);
        
        // Mostrar el resultado
        if (posicionMayor != -1) {
            JOptionPane.showMessageDialog(null, 
                "El número más grande es: " + numeros[posicionMayor] + 
                "\nSe encuentra en la posición: " + (posicionMayor + 1));
        } else {
            JOptionPane.showMessageDialog(null, "No se ingresaron números válidos.");
        }
    }
}
