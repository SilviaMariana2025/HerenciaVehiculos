public class Moto extends Vehiculo {
    int cilindraje;

    public Moto(String placa, String modelo, int cilindraje) {
        super(placa, modelo);
        this.cilindraje = cilindraje;
    }

    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("cilindraje: " + this.cilindraje + " cc");
        
    }
}
