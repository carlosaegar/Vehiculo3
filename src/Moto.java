public class Moto extends Vehiculo {
    private int cilindrada;

    // Constructor
    public Moto(String marca, String modelo, int anio, int cilindrada) {
        super(marca, modelo, anio); // Llama al constructor de la clase padre
        this.cilindrada = cilindrada;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // Llama al método de la clase padre
        System.out.println("Cilindrada: " + cilindrada + " cc");
    }
}