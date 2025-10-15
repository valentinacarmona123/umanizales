package arrays_exercises;
import utils.Utility3;
import javax.swing.*;

public class Exercise3 {
    public static void execute() {
        final int CANTIDAD_PRIMOS = 10;
        final int INICIO_RANGO = 100;
        final int FIN_RANGO = 300;
        
        // Encontrar los números primos en el rango especificado
        int[] primos = Utility3.findPrimesInRange(INICIO_RANGO, FIN_RANGO, CANTIDAD_PRIMOS);
        
        // Mostrar los números primos encontrados
        String mensaje = "Los primeros " + CANTIDAD_PRIMOS + " números primos entre " + 
                        INICIO_RANGO + " y " + FIN_RANGO + " son:\n\n" +
                        Utility3.formatArray(primos);
        
        JOptionPane.showMessageDialog(null, mensaje);
    }
}
