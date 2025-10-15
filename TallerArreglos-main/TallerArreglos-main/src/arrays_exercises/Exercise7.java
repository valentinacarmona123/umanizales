
package arrays_exercises;
import utils.Utility7;
import javax.swing.*;

public class Exercise7 {
    public static void execute() {
        final int CANTIDAD_NUMEROS = 10;
        
        // Leer los 10 números
        int[] numeros = Utility7.readNumbers(CANTIDAD_NUMEROS);
        
        // Encontrar la posición del número con mayor suma de dígitos
        int posicion = Utility7.findPositionOfMaxDigitSum(numeros);
        
        if (posicion != -1) {
            int numero = numeros[posicion];
            int sumaDigitos = Utility7.sumDigits(numero);
            
            String mensaje = "Números ingresados: " + java.util.Arrays.toString(numeros) +
                           "\n\nEl número con mayor suma de dígitos es: " + numero +
                           "\nSuma de sus dígitos: " + sumaDigitos +
                           "\nPosición en el arreglo: " + (posicion + 1);
            
            JOptionPane.showMessageDialog(null, mensaje, "Resultado", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "No se encontraron números válidos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
