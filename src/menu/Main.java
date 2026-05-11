package menu;
import proceso.ProductoDigital;

public class Main {
    public static void main(String[] args) {

        ProductoDigital p1 = new ProductoDigital("Laptop", 1200.0, 10);
        ProductoDigital p2 = new ProductoDigital("Mouse", 5.0, 20);

        System.out.println("DATOS DEL INVENTARIO");
        p1.mostrarInfo();
        p2.mostrarInfo();
    }
}