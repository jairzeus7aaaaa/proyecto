class Naranja {
    String variedad;
    int precioPorPieza;
    int stock;

    public Naranja(String variedad, int precioPorPieza, int stock) {
        this.variedad = variedad;
        this.precioPorPieza = precioPorPieza;
        this.stock = stock;
    }

    public void venderPiezas(int cantidad) {
        this.stock = this.stock - cantidad;
        System.out.println("¡Se vendieron " + cantidad + " naranjas!");
    }

    public void mostrarInventario() {
        System.out.println("Variedad: " + variedad + " | Precio: $" + precioPorPieza + " | Quedan: " + stock + " piezas.");
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- INVENTARIO DE LA FRUTERÍA DE ZEUS ---");

        Naranja naranja1 = new Naranja("Sin semilla", 5, 100);

        naranja1.mostrarInventario();
        naranja1.venderPiezas(3);

        System.out.println("\n--- Inventario Actualizado ---");
        naranja1.mostrarInventario();
    }
}
