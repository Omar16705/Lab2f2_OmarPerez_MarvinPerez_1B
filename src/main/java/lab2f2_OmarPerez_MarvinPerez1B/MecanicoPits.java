package lab2f2_OmarPerez_MarvinPerez1B;

import java.time.LocalDate;

public class MecanicoPits extends   MiembroEscuderia
{
    //Clase hecha por Omar.Marvin

    private String especialidad;

    public MecanicoPits(String nombre, int identificacion, String correoElectronico, int numeroEmpleado, LocalDate fechaIngreso, String especialidad)
    {
        super(nombre, identificacion, correoElectronico, numeroEmpleado, fechaIngreso);
        this.especialidad = especialidad;
    }


    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.printf("\nLa especialidad es: "+especialidad);
    }
}
