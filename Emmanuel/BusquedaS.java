//Emmanuel roman bañuelos
/* Busca un número en un arreglo con búsqueda secuencial, revisando uno por uno. */
import java.util.Scanner;

public class BusquedaS {
    public static void main(String[] args) {
        int arr[]={4153,7964,4646,1622,4573,4009,238, 5937,3712,3975,8361,9812,
        6834,9437 ,4309, 6471,2139,6800,6528,4317,3976,1137,4986,7165,1791,
        8395,6365,6943 ,5079, 7785,4325,2450,2266,1989,315,4397,626,2726,
        4070,2603,5089,3185,3248,5962,6112,6814,8492,9615,666,4066,3626,6584,
        5824,4844,640,3088,1443,4564,5684,7733,6993,6063,5350,4791,7720,7867,
        2213,949,7007,1772,4808,3024,5064,9098,9994,1424,8885,5534,5016,404,
        4772,9046,2484,1533,2709,3984,3948,1225,1314,7194,6791,6666,3204,
        8763,4748,7001,3225,797,4534,8282};
        //llenarArreglo(arr, 10000);
        imprimir(arr);
        Scanner b=new Scanner(System.in);
        System.out.print("Escribe el numero que quieres buscar: ");
        int numeroB=b.nextInt();
        int p=buscar(arr, numeroB);

        if(p<0){
            System.out.println(":,v no esta");
        }else{
            System.out.println("El numero esta en la posicion: "+ p);
        }
    }

    public static void llenarArreglo(int arr[],int maximo){
        /*for (int i = 0; i < arr.length; i++) {
            arr[i]=(int)(Math.random()*maximo);
        }
       arr={4153,7964,4646,1622,4573,4009,238, 5937,3712,3975,8361,9812,
        6834,9437 ,4309, 6471,2139,6800,6528,4317,3976,1137,4986,7165,1791,
        8395,6365,6943 ,5079, 7785,4325,2450,2266,1989,315,4397,626,2726,
        4070,2603,5089,3185,3248,5962,6112,6814,8492,9615,666,4066,3626,6584,
        5824,4844,640,3088,1443,4564,5684,7733,6993,6063,5350,4791,7720,7867,
        2213,949,7007,1772,4808,3024,5064,9098,9994,1424,8885,5534,5016,404,
        4772,9046,2484,1533,2709,3984,3948,1225,1314,7194,6791,6666,3204,
        8763,4748,7001,3225,797,4534,8282};*/
    }//Llenar arreglo

    public static void imprimir(int arr[]){
        System.out.println("----------------------------");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+"\t");
        }
        System.out.println("\n----------------------------");
    }//Imprimir

    public static int buscar(int arr[], int busca){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==busca){
                return i;
            }
        }
        return -1;
    }

}
