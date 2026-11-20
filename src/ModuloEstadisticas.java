public class ModuloEstadisticas implements ObservadorInventario {
    private int totalMovimientos = 0;
    @Override
    public void actualizar(String nombreProducto, int cambio, int stockActual){
        //Lleva la cuenta de todos los movimientos de stock del producto
        totalMovimientos++;
        System.out.println("Estadísticas: Movimiento #" +totalMovimientos+ " en '" +nombreProducto+ "' (Variación: " +cambio+ " | Stock restante: " +stockActual+ ")");
    }
}