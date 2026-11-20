import java.util.ArrayList;
import java.util.List;

public class ProductoInventario{
    private String nombre;
    private int stock;
    //En vez de guardar referencias a facturación o estadísticas, solo tengo una lista de la interfaz
    private List<ObservadorInventario> oyentes;
    public ProductoInventario(String nombre, int stockInicial){
        this.nombre = nombre;
        this.stock = stockInicial;
        this.oyentes = new ArrayList<>();
    }
    public void suscribir(ObservadorInventario oyente){
        if (oyente != null && !oyentes.contains(oyente)){
            oyentes.add(oyente);
        }
    }
    public void desuscribir(ObservadorInventario oyente){
        oyentes.remove(oyente);
    }
    //Recorre la lista y avisa sin conocer qué módulos concretos están escuchando
    private void notificar(int cambio){
        for(ObservadorInventario oyente : new ArrayList<>(oyentes)){
            oyente.actualizar(nombre, cambio, stock);
        }
    }
    //Única responsabilidad: actualizar el stock (positivo para ingreso, negativo para salida) y notificar
    public void modificarStock(int cantidad){
        if(this.stock + cantidad < 0){
            System.out.println("\n[Inventario] Error: no hay stock suficiente de '" +nombre+ "'.");
            return;
        }
        this.stock += cantidad;
        System.out.println("\n[Inventario] '" +nombre+ "' modificado (" +cantidad+ "). Stock actual: " +stock);
        notificar(cantidad);
    }
}