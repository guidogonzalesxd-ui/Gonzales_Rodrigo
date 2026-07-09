package App;

public class Auto extends Vehiculo {
    public Auto(String marca, String modelo, double precio) {
        super(marca, modelo, precio);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Auto: " + marca + " " + modelo + " - $" + precio);
    }
}
