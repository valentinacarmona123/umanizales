package arrays_exercises;
import utils.Utility5;
import javax.swing.*;

public class Exercise5 {
    public static void execute() {
        final int CANTIDAD_NUMEROS = 10;
        
        // Leer los 10 números
        int[] numeros = Utility5.readNumbers(CANTIDAD_NUMEROS);
        
        // Encontrar el número mayor y cuántas veces aparece
        int[] resultado = Utility5.findMaxAndCount(numeros);
        int maximo = resultado[0];
        int veces = resultado[1];
        
        // Mostrar el resultado
        if (veces == 1) {
            JOptionPane.showMessageDialog(null, 
                "El número mayor es " + maximo + " y aparece 1 vez.",
                "Resultado", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, 
                "El número mayor es " + maximo + " y aparece " + veces + " veces.",
                "Resultado", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
