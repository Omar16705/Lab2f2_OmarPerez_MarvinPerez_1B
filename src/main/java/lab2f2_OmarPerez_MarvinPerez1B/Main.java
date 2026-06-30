package lab2f2_OmarPerez_MarvinPerez1B;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public class Main
{
    public static void main(String[] args)
    {
        LocalDate localDate = LocalDate.now();
        LocalDateTime hoy = LocalDateTime.now();
        Date date = new Date();

        Espectador espectador1 = new Espectador("Camila Perez",1466646,"camila@gmail.com",12345);
        MecanicoPits mecanicoPits1 = new MecanicoPits("Eduardo Guzman",145221,"eduardo@gmail.com",12345,localDate,"Llantas");
        Piloto piloto1 = new Piloto("Omar Perez",215465,"omarperez@gmail.com",45211,localDate,"L234567");
        Vehiculo vehiculo1 = new Vehiculo(12,"P1234-133",6,"13868757");

        Carrera carrera1 = new Carrera("Monaco","CDC001","Francia",date,"En comienzo");
        carrera1.agregarEspectador(espectador1);
        carrera1.agregarMecacanicos(mecanicoPits1);
        carrera1.agregarPiloto(piloto1);
       carrera1.mostrarInformacionCarrera();

        piloto1.agregarVehiculoAsignado(vehiculo1);
        System.out.printf("\n");
       piloto1.mostrarVehiculosAsignados();
        System.out.printf("\n");
        espectador1.mostrarInfo();
        System.out.printf("\n");
       mecanicoPits1.mostrarInfo();

        vehiculo1.mostrarNumeroMotor();


    }
}