//Emmanuel roman bañuelos
/* Ordena un arreglo con quicksort y busca un número con búsqueda binaria recursiva. */

import java.util.Scanner;

public class BusquedaBi {
    public static void main(String[] args) {
        int arr[]={
            4965,4646,1189,7772,1947,5638,4022,7826,6362,7998,3828,6705,2990,4526,6716,7726,3230,9821,5287,4236,915, 3586,6085,7299,4241,9742,7982,  8224,4709,3032,3656,7711,
            4616,6393,4533,9019,3075,4390,727, 3384,6811,234, 1401,2113,6047,6540,7699,1277,7677,2830,9951,1719,7630,  6054,3203,9235,1820,3879,283, 7186,434, 4366,9603,6575,
            3390,9786,5688,6663,5803,6810,3999,2560,1024,53,  8091,4933,5382,1073,6309,  939, 3177,296, 7312,4823,2630,5087,8555,1212,3548,3160,9512,4109,5234,6922,1932,9778,
            8856,937, 2670,2331
    };
        //llenararreglo(arr, 10000);
        Quick(arr, 0, arr.length-1);
       imprimir(arr);
        Scanner b=new Scanner(System.in);
        System.out.print("Escribe el numero que quieres buscar: ");
        int numeroB=b.nextInt();
        int p=buscar(arr, numeroB,0,arr.length-1);
        if(p<0){
            System.out.print(":c no esta");
        }else{
            System.out.print("El numero esta en la posision: "+p);
        }
    }
    public static void llenararreglo(int arr[],int maximo){
       // for (int i = 0; i <arr.length; i++) {
         //   arr[i]=(int)(Math.random()*maximo);

        //
    }//llenar areglo
     public static void imprimir(int[]A){
        System.out.println("---------------------------------------------");
        for (int i = 0; i < A.length; i++) {
            System.out.print(A[i]+"\t");
        }
        System.out.println("\n---------------------------------------------");
    }//imprimir arreglo 
    public static int buscar(int arr[],int busca,int ini,int fim){
        if(ini>fim){
            return-1;
        }
        int mitad=(ini+fim)/2;
        if(arr[mitad]==busca){
            return mitad;
        }
        if(busca<arr[mitad]){
            return buscar(arr,busca,ini,mitad-1);
        }
        if(busca>arr[mitad]){
            return buscar(arr, busca, mitad+1, fim);
        }
        return -1;
    }//buscar
     public static void swap(int[]A,int i,int j ){
        int temp=A[i];
        A[i]=A[j];
        A[j]=temp;

    }//swap
     public static void Quick(int[]A,int izq , int der){
        if(izq>=der){
            return;
        }
        int pos =particion(A, izq,der);
        Quick(A, izq, pos-1);//quik para los valores mas chicos que el pivote
        Quick(A, pos+1, der);//quik para los valores mas grandes que el pivote
    }//quik
     public static int  particion (int []A,int izq, int der){
        int pivote = A[izq];
        int idx = izq+1;
        for (int i = izq+1; i <= der; i++) {
            if ( A[i]<pivote){
                swap(A, i, idx);
                idx++;
            }
            swap(A, izq, idx-1);
           // System.out.println("pivote :"+pivote);
            //imprimir(A);
        }
        return idx-1;
    }  //particion
}