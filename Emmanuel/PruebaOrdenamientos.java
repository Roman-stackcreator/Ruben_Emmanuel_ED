//Emmanuel roman bañuelos
/* Genera 50 números aleatorios y los ordena con burbuja, mostrando antes y después. */
public class PruebaOrdenamientos {
    public static void main(String[] args) {
        int[]arr = Ordenamientos.generaArreglo(50, 10000);
        Ordenamientos.imprimir(arr);
        Ordenamientos.burbuja(arr);
        Ordenamientos.imprimir(arr);
        
    }
}
