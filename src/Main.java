import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("Restaurante La Mar - Moraira - Pedidos v2.0");

        List<Producto> pedido = new ArrayList<>();
        pedido.add(new Plato("Paella", 14));
        pedido.add(new Bebida("Refresco", 2.5));
        pedido.add(new Postre("Flan", 4));

        int unidades = 2;
        double total = 0;
        for (Producto p : pedido) {
            double precio = p.precioPedido(unidades);
            System.out.printf("%s: %.2f €%n", p, precio);
            total += precio;
        }
        System.out.printf("Total por %d unidades: %.2f €%n", unidades, total);
    }
}
