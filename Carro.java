public class Carro extends Vehiculo {
    int numPuertas;

    public Carro(String placa, String modelo, int numPuertas) {
        super(placa, modelo);
        this.numPuertas = numPuertas;
    }


    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("número de puertas: " + this.numPuertas);
    }
}
