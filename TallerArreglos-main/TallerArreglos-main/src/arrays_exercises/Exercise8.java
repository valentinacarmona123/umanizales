package arrays_exercises;

import utils.Utility8;

import javax.swing.*;

public class Exercise8 {
    public static void execute() {
        int size = Utility8.readInteger("Ingrese la cantidad de números");
        int[] numeros = Utility8.readIntegerArray("Ingrese número ",size);
        ///  la parte del factorial
        long[] factorials = new long[size];
        for(int i=0; i<size; i++) {
            factorials[i] = Utility8.calculateFactorial(numeros[i]);
        }
        JOptionPane.showMessageDialog(null,
                Utility8.showArrayLongs(factorials));


    }
}
