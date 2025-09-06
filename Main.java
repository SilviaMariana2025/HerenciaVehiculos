import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ingrese placa carro:");
        String placaCarro = sc.nextLine();

        System.out.println("ingrese modelo carro:");
        String modeloCarro = sc.nextLine();

        System.out.println("ingrese número puertas carro:");
        int numPuertas = sc.nextInt();
        sc.nextLine();

        Carro carro1 = new Carro(placaCarro, modeloCarro, numPuertas);

        System.out.println("ingrese placa moto:");
        String placaMoto = sc.nextLine();

        System.out.println("ingrese modelo moto:");
        String modeloMoto = sc.nextLine();

        System.out.println("ingrese cilindraje moto:");
        int cilindraje = sc.nextInt();

        Moto moto1 = new Moto(placaMoto, modeloMoto, cilindraje);

        System.out.println("información carro:");
        carro1.mostrarInformacion();

        System.out.println("información  moto:");
        moto1.mostrarInformacion();

        sc.close();
    }
}
