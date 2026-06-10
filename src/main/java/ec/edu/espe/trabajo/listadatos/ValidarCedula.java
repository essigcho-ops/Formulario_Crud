/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.trabajo.listadatos;

/**
 *
 * @author Ordenador
 */
public class ValidarCedula {

    public static boolean validar(String cedula) {

        if (cedula.length() != 10) {
            return false;
        }

        int suma = 0;

        for (int i = 0; i < 9; i++) {

            int num = Character.getNumericValue(cedula.charAt(i));

            if (i % 2 == 0) {

                num = num * 2;

                if (num > 9) {
                    num = num - 9;
                }
            }

            suma += num;
        }

        int decena = ((suma / 10) + 1) * 10;

        int digitoValidador = decena - suma;

        if (digitoValidador == 10) {
            digitoValidador = 0;
        }

        int ultimoDigito = Character.getNumericValue(cedula.charAt(9));

        return digitoValidador == ultimoDigito;
    }
}
