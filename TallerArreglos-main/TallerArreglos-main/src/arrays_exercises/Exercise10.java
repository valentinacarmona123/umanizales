
package arrays_exercises;

import utils.Utility10;
import javax.swing.*;

public class Exercise10 {
    public static void execute() {
        // Solicitar la cantidad de personas a registrar
        int cantidadPersonas = 0;
        boolean cantidadValida = false;

        while (!cantidadValida) {
            try {
                String input = JOptionPane.showInputDialog("Ingrese la cantidad de personas a registrar:");
                cantidadPersonas = Integer.parseInt(input);

                if (cantidadPersonas > 0) {
                    cantidadValida = true;
                } else {
                    JOptionPane.showMessageDialog(null, "Por favor ingrese un número mayor que cero.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número entero válido.");
            }
        }

        // Leer los datos de las personas
        Utility10.Persona[] personas = Utility10.leerDatosPersonas(cantidadPersonas);

        // Generar y mostrar el reporte
        String reporte = Utility10.generarReporte(personas);

        // Mostrar el reporte en un JTextArea dentro de un JScrollPane
        JTextArea textArea = new JTextArea(20, 50);
        textArea.setText(reporte);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(textArea);

        JOptionPane.showMessageDialog(
                null,
                scrollPane,
                "Estadísticas de la Universidad",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
