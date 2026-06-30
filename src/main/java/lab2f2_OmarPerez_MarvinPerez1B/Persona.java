package lab2f2_OmarPerez_MarvinPerez1B;

public abstract class Persona
{
    //Clase hecha por Omar.Marvin
    protected String nombre;
    protected int identificacion;
    protected String correoElectronico;

    public Persona(String nombre, int identificacion, String correoElectronico)
    {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.correoElectronico = correoElectronico;
    }

    public void mostrarInfo()
    {
        System.out.printf("El nombre es: "+nombre+", su identificacion es: "+identificacion+" y su correo electronico es: "+correoElectronico);
    }

    public String getNombre() {
        return nombre;
    }

    public int getIdentificacion() {
        return identificacion;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public Boolean mostrarIdentificacion()
    {

        System.out.printf("Mostrando la identificacion: "+identificacion);
        return true;
    }

}
