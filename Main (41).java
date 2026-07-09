package App;

public class Moto extends Vehiculo {
    public Moto(String marca, String modelo, double precio) {
        super(marca, modelo, precio);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Moto: " + marca + " " + modelo + " - $" + precio);
    }
}