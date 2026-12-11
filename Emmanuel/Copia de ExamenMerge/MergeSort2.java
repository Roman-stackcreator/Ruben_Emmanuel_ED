//Emmanuel roman bañuelos
/* Merge sort para arreglos de Alumno, ordenándolos con compareTo. */
import java.util.Arrays;

public class MergeSort2 {   
    public static  void merge(Alumno[] arr, int ini, int fin){
        if(ini >= fin){
            return;
        }
        int mitad = (ini + fin)/2;
        merge(arr, ini, mitad);
        merge(arr, mitad+1, fin);
        
        mezclar(arr, ini, mitad, fin);
    } 

    public static void mezclar(Alumno[] arr, int ini, int mitad, int fin){
        Alumno[] izq = Arrays.copyOfRange(arr, ini, mitad+1);
        Alumno[] der = Arrays.copyOfRange(arr, mitad+1, fin+1);
        int i = 0;
        int d = 0;
        int k = ini;
        
        while(i < izq.length && d < der.length){
            if(izq[i].compareTo(der[d]) <= 0){
                arr[k] = izq[i];
                i++;
            } else {
                arr[k] = der[d];
                d++;
            }
            k++;
        } // While

        while (i < izq.length) {
            arr[k] = izq[i];
            i++;
            k++;
        } // while 2

        while (d < der.length) {
            arr[k] = der[d];
            d++;
            k++;
        } // while 3
    } // mezclar
}

