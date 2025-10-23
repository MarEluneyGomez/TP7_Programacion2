/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kata3;

public class EmpleadoPlanta extends Empleado {
    private double sueldoBase;
    private double antiguedad;

    public EmpleadoPlanta(String nombre, double sueldoBase, double antiguedad) {
        super(nombre);
        this.sueldoBase = sueldoBase;
        this.antiguedad = antiguedad;
    }

    @Override
    public double calcularSueldo() {
        return sueldoBase + antiguedad * 2000;
    }
}
