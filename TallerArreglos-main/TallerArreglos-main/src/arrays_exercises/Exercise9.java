package arrays_exercises;
import utils.Utility9;
import javax.swing.*;

public class Exercise9 {
    public static void execute() {
        final int CANTIDAD_NUMEROS = 10;
        
        // Leer los 10 números
        int[] numeros = Utility9.readNumbers(CANTIDAD_NUMEROS);
        
        // Generar las secuencias
        String secuencias = Utility9.generateSequences(numeros);
        
        // Mostrar el resultado en un JTextArea dentro de un JScrollPane
        // para manejar grandes cantidades de texto
        JTextArea textArea = new JTextArea(20, 40);
        textArea.setText(secuencias);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        JOptionPane.showMessageDialog(
            null, 
            scrollPane, 
            "Secuencias generadas", 
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
