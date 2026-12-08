public class Postre extends Producto {

    private static final double NATA = 1.5;

    public Postre(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public double precioPedido(int unidades) {
        return unidades * (getPrecio() + NATA);
    }
}