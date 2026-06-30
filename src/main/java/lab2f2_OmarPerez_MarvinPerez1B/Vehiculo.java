package lab2f2_OmarPerez_MarvinPerez1B;

public class Vehiculo
{
    //Clase hecha por Omar.Marvin

    private int cantidadCilindros;
    private String matricula;
    private Motor motor;
    private Chasis chasis;

    public Vehiculo(int cantidadCilindros, String matricula, int numeroAlerones, String numeroMotor)
    {
        this.cantidadCilindros = cantidadCilindros;
        this.matricula = matricula;
        this.motor = new Motor(numeroMotor);
        this.chasis = new Chasis(numeroAlerones);
    }

    public void mostrarVehiculo()
    {
        System.out.printf("La cantidad de cilindros es: "+cantidadCilindros+", la matricula es: "+matricula);
    }

    public void mostrarNumeroMotor()
    {
        System.out.printf("El numero del motor es: \n");
        System.out.printf(motor.getNumeroMotor());
    }




}
