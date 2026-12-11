//Emmanuel roman bañuelos
/* Ordena un arreglo de 20 enteros con quicksort, mostrando cada partición. */
public class QuickSort{
    public static void imprimir(int arr[]){
        System.out.println("----------------------------");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+"\t");
        }
        System.out.println("\n----------------------------");
    }
    public static void swap(int arr[],int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static void main(String[] args) {
        int numeros[]={42,17,8,99,23,56,4,71,33,15,88,2,61,47,29,90,11,53,36,74};
        imprimir(numeros);
        quick(numeros, 0, numeros.length-1);
    }
    public static void quick(int arr[],int izq, int der){
        if(izq>=der){
            return;
        }
        int pos=particion(arr,izq,der);
        quick(arr, izq, pos-1);
        quick(arr, pos+1, der);
    }
    public static int particion(int arr[], int izq, int der){
        int pivote=arr[izq];
        int indice=izq+1;
        for (int i = izq+1; i <= der; i++) {
            if(arr[i]<pivote){
                swap(arr, i, indice);
                indice++;
            }
        }
        swap(arr,izq,indice-1);
        System.out.println("pivote: "+pivote);
        imprimir(arr);
        return indice-1;
    }
}










