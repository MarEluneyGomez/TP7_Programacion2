/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kata3;

public class MainKata3 {
    public static void main(String[] args) {
        Empleado[] empleados = {
            new EmpleadoPlanta("María", 50000, 5),
            new EmpleadoTemporal("Juan", 20, 3000)
        };

        for (Empleado e : empleados) {
            System.out.println(e.getNombre() + " - Sueldo: $" + e.calcularSueldo());

            if (e instanceof EmpleadoPlanta) {
                System.out.println("Tipo: Planta");
            } else if (e instanceof EmpleadoTemporal) {
                System.out.println("Tipo: Temporal");
            }
        }
    }
}
