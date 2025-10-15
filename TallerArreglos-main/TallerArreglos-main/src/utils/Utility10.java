package utils;

import javax.swing.*;

public class Utility10 {
    public static class Persona {
        public String cedula;
        public int sexo; // 1-Masculino, 2-Femenino
        public int sueldo;
        public boolean trabaja; // true-Trabaja, false-No trabaja
    }

    public static Persona[] leerDatosPersonas(int cantidad) {
        Persona[] personas = new Persona[cantidad];
        
        for (int i = 0; i < cantidad; i++) {
            personas[i] = new Persona();
            
            // Leer cédula
            personas[i].cedula = JOptionPane.showInputDialog("Ingrese la cédula de la persona " + (i + 1) + ":");
            
            // Leer sexo
            boolean sexoValido = false;
            while (!sexoValido) {
                try {
                    String sexoStr = JOptionPane.showInputDialog(
                        "Ingrese el sexo (1-Masculino, 2-Femenino) para " + personas[i].cedula + ":");
                    personas[i].sexo = Integer.parseInt(sexoStr);
                    if (personas[i].sexo == 1 || personas[i].sexo == 2) {
                        sexoValido = true;
                    } else {
                        JOptionPane.showMessageDialog(null, "Por favor ingrese 1 para Masculino o 2 para Femenino.");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Por favor ingrese un número válido (1 o 2).");
                }
            }
            
            // Leer si trabaja
            boolean trabajoValido = false;
            while (!trabajoValido) {
                try {
                    String trabajaStr = JOptionPane.showInputDialog(
                        "¿La persona " + personas[i].cedula + " trabaja? (1-Sí, 2-No):");
                    int trabaja = Integer.parseInt(trabajaStr);
                    if (trabaja == 1 || trabaja == 2) {
                        personas[i].trabaja = (trabaja == 1);
                        trabajoValido = true;
                    } else {
                        JOptionPane.showMessageDialog(null, "Por favor ingrese 1 para Sí o 2 para No.");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Por favor ingrese un número válido (1 o 2).");
                }
            }
            
            // Leer sueldo si trabaja
            if (personas[i].trabaja) {
                boolean sueldoValido = false;
                while (!sueldoValido) {
                    try {
                        String sueldoStr = JOptionPane.showInputDialog(
                            "Ingrese el sueldo para " + personas[i].cedula + ":");
                        personas[i].sueldo = Integer.parseInt(sueldoStr);
                        if (personas[i].sueldo > 0) {
                            sueldoValido = true;
                        } else {
                            JOptionPane.showMessageDialog(null, "El sueldo debe ser mayor que cero.");
                        }
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Por favor ingrese un número entero válido.");
                    }
                }
            } else {
                personas[i].sueldo = 0;
            }
        }
        
        return personas;
    }
    
    public static String generarReporte(Persona[] personas) {
        int totalPersonas = personas.length;
        int totalHombres = 0;
        int totalMujeres = 0;
        int hombresQueTrabajan = 0;
        int mujeresQueTrabajan = 0;
        int sumaSueldosHombres = 0;
        int sumaSueldosMujeres = 0;
        
        // Contar estadísticas
        for (Persona p : personas) {
            if (p.sexo == 1) { // Hombre
                totalHombres++;
                if (p.trabaja) {
                    hombresQueTrabajan++;
                    sumaSueldosHombres += p.sueldo;
                }
            } else { // Mujer
                totalMujeres++;
                if (p.trabaja) {
                    mujeresQueTrabajan++;
                    sumaSueldosMujeres += p.sueldo;
                }
            }
        }
        
        // Calcular porcentajes
        double porcentajeHombres = (double) totalHombres / totalPersonas * 100;
        double porcentajeMujeres = (double) totalMujeres / totalPersonas * 100;
        
        double porcentajeHombresTrabajan = totalHombres > 0 ? 
            (double) hombresQueTrabajan / totalHombres * 100 : 0;
        double porcentajeMujeresTrabajan = totalMujeres > 0 ? 
            (double) mujeresQueTrabajan / totalMujeres * 100 : 0;
            
        double sueldoPromedioHombres = hombresQueTrabajan > 0 ? 
            (double) sumaSueldosHombres / hombresQueTrabajan : 0;
        double sueldoPromedioMujeres = mujeresQueTrabajan > 0 ? 
            (double) sumaSueldosMujeres / mujeresQueTrabajan : 0;
        
        // Construir el reporte
        StringBuilder reporte = new StringBuilder();
        reporte.append("=== ESTADÍSTICAS DE LA UNIVERSIDAD ===\n\n");
        reporte.append(String.format("Porcentaje de hombres: %.2f%%\n", porcentajeHombres));
        reporte.append(String.format("Porcentaje de mujeres: %.2f%%\n\n", porcentajeMujeres));
        reporte.append(String.format("Porcentaje de hombres que trabajan: %.2f%%\n", porcentajeHombresTrabajan));
        reporte.append(String.format("Sueldo promedio de hombres que trabajan: $%,.2f\n\n", sueldoPromedioHombres));
        reporte.append(String.format("Porcentaje de mujeres que trabajan: %.2f%%\n", porcentajeMujeresTrabajan));
        reporte.append(String.format("Sueldo promedio de mujeres que trabajan: $%,.2f", sueldoPromedioMujeres));
        
        return reporte.toString();
    }
}
