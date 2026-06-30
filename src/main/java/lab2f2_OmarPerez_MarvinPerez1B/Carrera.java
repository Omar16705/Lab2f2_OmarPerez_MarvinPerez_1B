package lab2f2_OmarPerez_MarvinPerez1B;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Carrera
{
    //Clase hecha por Omar.Marvin

    private String codigoCarrera;
    private String circuito;
    private String ciudad;
    private Date fechaCarrera;
    private List<MecanicoPits> listaMecanicos;
    private List<Espectador> listaEspectadores;
    private List<Piloto> listaPiloto;
    private String estado;

    public Carrera(String circuito, String codigoCarrera, String ciudad, Date fechaCarrera, String estado)
    {
        this.circuito = circuito;
        this.codigoCarrera = codigoCarrera;
        this.ciudad = ciudad;
        this.fechaCarrera = fechaCarrera;
        this.estado = estado;
        this.listaEspectadores = new ArrayList<>();
        this.listaMecanicos = new ArrayList<>();
        this.listaPiloto = new ArrayList<>();
    }

    public void mostrarInformacionCarrera()
    {
        System.out.printf("El codigo de la carrera es: "+codigoCarrera+", el circuito es: "+circuito+", la ciudad es: "+ciudad+", la fecha de la carrera: "+fechaCarrera+" y el estado de la carrera es: "+estado);
    }

    public void agregarEspectador(Espectador espectador)
    {
        listaEspectadores.add(espectador);
    }

    public void agregarMecacanicos(MecanicoPits mecanicoPits)
    {
        listaMecanicos.add(mecanicoPits);
    }

    public void agregarPiloto(Piloto piloto)
    {
        listaPiloto.add(piloto);
    }




}
