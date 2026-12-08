public class Plato extends Producto {

    public Plato(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public double precioPedido(int unidades) {
        double precio = unidades * getPrecio();
        if (unidades >= 4) {
            precio = precio * 0.9;
        }
        return precioFinal;
    }
