
import java.util.List;


public class TP6Ejercicio1 {

    public static void main(String[] args) {
       
        Inventario inventario = new Inventario();
        
        Producto producto1 = new Producto("P001", "Galletitas Secas", 1500.0, 25, Producto.CategoriaProducto.ALIMENTOS);        
        Producto producto2 = new Producto("P002", "Celular", 200000.0, 15, Producto.CategoriaProducto.ELECTRONICA);
        Producto producto3 = new Producto("P003", "Remera", 50000.0, 30, Producto.CategoriaProducto.ROPA);
        Producto producto4 = new Producto("P004", "Cortinas", 10500.0, 12, Producto.CategoriaProducto.HOGAR);
        Producto producto5 = new Producto("P005", "Sabanas", 10500.0, 8, Producto.CategoriaProducto.HOGAR);
        
        inventario.agregarProducto(producto1);
        inventario.agregarProducto(producto2);
        inventario.agregarProducto(producto3);
        inventario.agregarProducto(producto4);
        inventario.agregarProducto(producto5);
        
        System.out.println("----------LISTA DE PRODUCTOS--------------");
        inventario.listarProductos();
        
        System.out.println("--------BUSCAR UN PRODUCTO POR ID-----------------");
        Producto buscado = inventario.buscarProductoPorId("P005");
        buscado.mostrarInfo();
        
        System.out.println("--------FILTRAR POR CATEGORIA----------");
        List<Producto> productosPorCategoria = inventario.filtrarPorCategoria(Producto.CategoriaProducto.HOGAR);
        for ( Producto p : productosPorCategoria){
            p.mostrarInfo();
        }
        
        System.out.println("----------ELIMINAR PRODUCTO-----------");
        inventario.eliminarProducto("P001");
        inventario.listarProductos();
        
        System.out.println("----------ACTUALIZAR STOCK-------------");
        inventario.actualizarStock("P002", 5);
        inventario.buscarProductoPorId("P002").mostrarInfo();
        
        System.out.println("-------------TOTAL STOCK-------------");
        System.out.println( inventario.obtenerTotalStock());
       
        
        System.out.println("----------PRODUCTO CON MAYOR STOCK---------------");
        inventario.obtenerProductoMayorStock().mostrarInfo();
        
        System.out.println("-------PRODUCTOS ENTRE $1000 Y $15000-----------------");
        List<Producto> productosEnLimite = inventario.filtrarProductosPorPrecio(1000.0, 15000.0);
        for (Producto p : productosEnLimite){
            p.mostrarInfo();
        }
        
        System.out.println("----------CATEGORIAS----------");
        inventario.mostrarCategoriasDisponibles();
        
        System.out.println("----------TOTAL PRODUCTOS CREADOS---------");
        System.out.println("Total productos creados: " + Producto.getTotalProdcutosCreados());
        
        
        
        
        
    }
    
}
