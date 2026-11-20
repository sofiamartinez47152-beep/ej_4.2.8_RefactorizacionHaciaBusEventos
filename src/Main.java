public class Main {
    public static void main(String[] args) {
        ProductoInventario mouse = new ProductoInventario("Mouse Inalámbrico", 20);
        //Creo los módulos externos usando la interfaz abstracta
        ObservadorInventario facturacion = new ModuloFacturacion();
        ObservadorInventario estadisticas = new ModuloEstadisticas();
        //Conecto los módulos al producto desde afuera
        mouse.suscribir(facturacion);
        mouse.suscribir(estadisticas);
        //Simulo una venta (-3) y una reposición (+10)
        mouse.modificarStock(-3);
        mouse.modificarStock(10);
        //Desuscribo facturación para probar que los módulos son independientes
        mouse.desuscribir(facturacion);
        //Ahora solo se entera el módulo de estadísticas
        mouse.modificarStock(-2);
    }
}