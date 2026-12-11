//Emmanuel roman bañuelos
/* Ordena un arreglo de enteros con merge sort (divide y mezcla). */
import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
        int[] arr = {4,1,100,132,5,7,67, 345,2};
        System.out.println(Arrays.toString(arr));
        System.out.println();
        merge(arr, 0, arr.length-1);
        System.out.println(Arrays.toString(arr));
    }   
    public static  void merge(int[] arr, int ini, int fin){
        if(ini >= fin){
            return;
        }
        int mitad = (ini + fin)/2;
        merge(arr, ini, mitad);
        merge(arr, mitad+1, fin);
        
        mezclar(arr, ini, mitad, fin);
    } 

    public static void mezclar(int[] arr, int ini, int mitad, int fin){
        int[] izq = Arrays.copyOfRange(arr, ini, mitad+1);
        int[] der = Arrays.copyOfRange(arr, mitad+1, fin+1);
        int i = 0;
        int d = 0;
        int k = ini;
        
        while(i < izq.length && d < der.length){
            if(izq[i] <= der[d]){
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

