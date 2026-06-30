package lab2f2_OmarPerez_MarvinPerez1B;

public class Espectador extends Persona
{
    //Clase hecha por Omar.Marvin

    private int numeroBoleto;

    public Espectador(String nombre, int identificacion, String correoElectronico, int numeroBoleto)
    {
        super(nombre, identificacion, correoElectronico);
        this.numeroBoleto = numeroBoleto;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.printf("\nEl numero de boleto es: "+numeroBoleto);
    }
}
