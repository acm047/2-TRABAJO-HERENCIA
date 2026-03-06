/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package segundo;

class Gerente extends Empleado {
    double bono;
    @Override
    double calcularSalario() {
        return salario + bono;
    }
}