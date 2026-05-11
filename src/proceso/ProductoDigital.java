package proceso;
public class ProductoDigital {
    private String nombre;
    private double precio;
    private int stock;
    public ProductoDigital(String nombre, double precio, int stock) {
        this.nombre = nombre;
        setPrecio(precio);
        setStock(stock);
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
        } else {
            System.out.println("Error: El precio no puede ser negativo.");
            this.precio = 0;
        }
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Error: El stock no puede ser negativo.");
            this.stock = 0;
        }
    }
    public void mostrarInfo() {
        System.out.println("Producto: " + nombre + "  Precio: " + precio + "  Stock: " + stock);
    }
}