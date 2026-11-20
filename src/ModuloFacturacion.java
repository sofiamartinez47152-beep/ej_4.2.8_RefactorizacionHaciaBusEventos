public class ModuloFacturacion implements ObservadorInventario{
    @Override
    public void actualizar(String nombreProducto, int cambio, int stockActual){
        //Si el cambio es negativo significa que hubo una venta/salida, así que genera factura
        if(cambio < 0){
            int unidadesVendidas = Math.abs(cambio);
            System.out.println("Facturación: Generando comprobante por " +unidadesVendidas+ " u. de '" +nombreProducto+ "'.");
        }else{
            System.out.println("Facturación: Ingreso de mercadería registrado (no requiere factura de venta).");
        }
    }
}