package arrays_exercises;
import utils.Utility6;
import javax.swing.*;

public class Exercise6 {
    public static void execute() {
        final int CANTIDAD_NUMEROS = 10;
        
        // Leer los 10 números
        int[] numeros = Utility6.readNumbers(CANTIDAD_NUMEROS);
        
        // Calcular el promedio y verificar si está en el arreglo
        int promedio = Utility6.calculateAverage(numeros);
        boolean promedioEnArreglo = Utility6.isAverageInArray(numeros);
        
        // Mostrar el resultado
        String mensaje = "Números ingresados: " + java.util.Arrays.toString(numeros) +
                        "\n\nPromedio entero: " + promedio +
                        "\n\nEl promedio " + (promedioEnArreglo ? "SÍ" : "NO") + 
                        " se encuentra en el arreglo.";
        
        JOptionPane.showMessageDialog(null, mensaje, "Resultado", JOptionPane.INFORMATION_MESSAGE);
    }
}
