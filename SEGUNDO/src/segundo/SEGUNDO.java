/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package segundo;

/**
 *
 * @author APRENDIZ SENA
 */
public class SEGUNDO {
    public static void main(String[] args) {
        Gerente g = new Gerente();
        g.nombre = "Carlos";
        g.salario = 3000;
        g.bono = 500;
        Desarrollador d = new Desarrollador();
        d.nombre = "Ana";
        d.salario = 2500;
        d.lenguaje = "Java";
        System.out.println("Salario gerente: " + g.calcularSalario());
        System.out.println("Salario desarrollador: " + d.calcularSalario());
    }
}