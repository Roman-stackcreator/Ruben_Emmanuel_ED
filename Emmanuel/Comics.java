//Emmanuel roman bañuelos
/* Genera 10 números aleatorios y los ordena con burbuja, mostrando cada pasada. */
public class Comics {
    public static void main(String[] args) {
        int [] arreglo= new int [10];
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i]=(int)(Math.random()*1000);
            
        }//for
        ordena(arreglo);
        imprimehorizontal(arreglo);
        
    }//main 
    public static void ordena(int arr[] ){
        int n=arr.length;
        for (int i = 0;i<n-1;i++) {
            boolean intercambio= false;
            for (int j=0;j<n-1-i;j++) {
                if (arr[j]>arr[j+1]) {
                    int temp;
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    intercambio=true;
                }
            }
            System.out.print(arr);
            if (!intercambio) {
                break;
            }
        }
        return;

    }//ordena
    public static void imprimehorizontal(int arreglo [] ){
        for (int i = 0;i==arreglo.length;i++) {
            System.out.print(arreglo[i]+"");
        }
    }
    
}
