package lab2f2_OmarPerez_MarvinPerez1B;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Piloto extends MiembroEscuderia
{
    //Clase hecha por Omar.Marvin

    private String numeroLicencia;
    private List<Vehiculo> listaVehiculos;

    public Piloto(String nombre, int identificacion, String correoElectronico, int numeroEmpleado, LocalDate fechaIngreso, String numeroLicencia)
    {
        super(nombre, identificacion, correoElectronico, numeroEmpleado, fechaIngreso);
        this.numeroLicencia = numeroLicencia;
        this.listaVehiculos = new ArrayList<>();
    }


    public void agregarVehiculoAsignado(Vehiculo vehiculo)
    {
        listaVehiculos.add(vehiculo);
    }

    public void mostrarVehiculosAsignados()
    {
        for (Vehiculo vehiculo : listaVehiculos)
        {
            vehiculo.mostrarVehiculo();
            System.out.printf("\n");
            mostrarInfo();
        }
    }


    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.printf("\nNumero de licencia: "+numeroLicencia);
    }
}
