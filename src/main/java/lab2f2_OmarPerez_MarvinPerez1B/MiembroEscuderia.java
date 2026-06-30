package lab2f2_OmarPerez_MarvinPerez1B;

import java.time.LocalDate;

public abstract class MiembroEscuderia extends Persona
{
    //Clase hecha por Omar.Marvin

    protected int numeroEmpleado;
    protected LocalDate fechaIngreso;

    public MiembroEscuderia(String nombre, int identificacion, String correoElectronico, int numeroEmpleado, LocalDate fechaIngreso)
    {
        super(nombre, identificacion, correoElectronico);
        this.numeroEmpleado = numeroEmpleado;
        this.fechaIngreso = fechaIngreso;
    }

    public int getNumeroEmpleado() {
        return numeroEmpleado;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.printf("\nNumero de empleado: "+numeroEmpleado);
        System.out.printf("\nFecha de ingreso: "+fechaIngreso);
    }
}
