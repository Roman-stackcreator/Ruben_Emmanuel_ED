//Emmanuel roman bañuelos
/* Utilidades de ordenamiento: burbuja, quicksort, búsqueda binaria y generación de arreglos aleatorios. */
public class Ordenamientos {
    public static void imprimir(int arr[]){
        System.out.println("----------------------------");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+"\t");
            if (i > 0 && i % 10 == 0) System.out.println();
        }
        System.out.println("\n----------------------------");
    }//Imprimir
     private static void swap(int arr[],int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }// Swap
    public static void quick(int arr[],int izq, int der){
        if(izq>=der){
            return;
        }
        int pos=particion(arr,izq,der);
        quick(arr, izq, pos-1);
        quick(arr, pos+1, der);
    }// Quick
    private static int particion(int arr[], int izq, int der){
        int pivote=arr[izq];
        int indice=izq+1;
        for (int i = izq+1; i <= der; i++) {
            if(arr[i]<pivote){
                swap(arr, i, indice);
                indice++;
            }
        }
        swap(arr,izq,indice-1);
        //System.out.println("pivote: "+pivote);
        //imprimir(arr);
        return indice-1;
    }// Particion
    public static void burbuja(int arr[]){
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i; j < arr.length; j++) {
                if (arr[j] < arr[i]) {
                    swap(arr, i, j);
                }
            }
        }
    }// Burbuja
    public static int buscar(int arr[], int busca,int inicio,int fin){
        if(inicio>fin){
            return -1;
        }
        int mitad=(inicio+fin)/2;
        if (arr[mitad]==busca) {
            return mitad;
        }
        if(busca<arr[mitad]){
            return buscar(arr,busca,inicio,mitad-1);
        }
        if (busca>arr[mitad]) {
            return buscar(arr, busca,mitad+1,fin);
            
        }

        
        return -1;
    }// Buscar
    public static int[] generaArreglo(int tam, int max){
        int arr[] = new int[tam];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (int)(Math.random()* max);
        }
        return arr;
    }
}
