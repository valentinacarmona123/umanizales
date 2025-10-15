package arrays_exercises;
import utils.Utility4;
import javax.swing.*;

public class Exercise4 {
    public static void execute() {
        final int CANTIDAD_NUMEROS = 10;
        
        // Leer los 10 números
        int[] numeros = Utility4.readNumbers(CANTIDAD_NUMEROS);
        
        // Encontrar los números que terminan en 4
        String resultado = Utility4.findNumbersEndingWithFour(numeros);
        
        // Mostrar el resultado
        JOptionPane.showMessageDialog(null, resultado);
    }
}
