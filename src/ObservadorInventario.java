//Interfaz común para desacoplar el inventario de los módulos que reaccionan a cambios de stock
public interface ObservadorInventario{
    void actualizar(String nombreProducto, int cambio, int stockActual);
}