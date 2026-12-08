public class Bebida extends Producto {

    private static final double HIELO = 0.5;

    public Bebida(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public double precioPedido(int unidades) {
        return unidades * (getPrecio() + HIELO);
    }
}
