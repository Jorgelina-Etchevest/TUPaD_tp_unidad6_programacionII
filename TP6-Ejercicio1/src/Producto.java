
public class Producto {
    
    private String id;
    private String nombre;
    private double precio; 
    private int cantidad;
    private CategoriaProducto categoria;
    private static int totalProductos = 0;

    public Producto(String id, String nombre, double precio, int cantidad, CategoriaProducto categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
        totalProductos++;  
        
    }

    public Producto(String id, String nombre, double precio, CategoriaProducto categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public CategoriaProducto getCategoria() {
        return categoria;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    public void mostrarInfo() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "Producto{" + "id=" + id + ", nombre=" + nombre + ", precio=" + precio + ", cantidad=" + cantidad + ", categoria=" + categoria + '}';
    }
    
    public static int getTotalProdcutosCreados() {
        return totalProductos;
    }
    
    public enum CategoriaProducto{
        ALIMENTOS("Productos comestibles"),
        ELECTRONICA("Dispositivos electronicos"),
        ROPA("Prendas de vestir"),
        HOGAR("Articulos del hogar");
        
        private final String descripcion;

        private CategoriaProducto(String descripcion) {
            this.descripcion = descripcion;
        }
        
        public String getDescripcion(){
            return descripcion;
        }
    }
    
}
