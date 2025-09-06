public class Vehiculo {
    String placa;
    String modelo;

    public Vehiculo (String placa, String modelo){
        this.placa = placa;
        this.modelo = modelo;
    }
    
    public void mostrarInformacion() {
        System.out.println("la placa del vehiculo es: " + this.placa + " el modelo del vehiculo es: " + this.modelo);
    }
}





