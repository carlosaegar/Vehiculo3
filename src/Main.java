public class Main {
    public static void main(String[] args) {

        // instancias de Coche y Moto
        Coche coche = new Coche("Toyota", "Corolla", 2020, 4);
        Moto moto = new Moto("Honda", "CBR", 2019, 600);

        System.out.println("Información del Coche:");
        coche.mostrarInfo();

        System.out.println("\nInformación de la Moto:");
        moto.mostrarInfo();
    }
}