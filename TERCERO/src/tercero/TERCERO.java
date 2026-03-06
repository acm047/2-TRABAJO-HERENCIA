/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tercero;

/**
 *
 * @author APRENDIZ SENA
 */
public class TERCERO {
    public static void main(String[] args) {
        Rectangulo r = new Rectangulo();
        r.base = 5;
        r.altura = 3;
        Circulo c = new Circulo();
        c.radio = 4;
        System.out.println("Area rectangulo: " + r.calcularArea());
        System.out.println("Area circulo: " + c.calcularArea());
    }
}