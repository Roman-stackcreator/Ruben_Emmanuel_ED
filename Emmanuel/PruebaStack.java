//Emmanuel roman bañuelos
/* Prueba la pila Stack de Java: mete 10 números y los saca 15 veces, atrapando la pila vacía. */
import java.util.Stack;
public class PruebaStack{
	public static void main(String[] args) {
		Stack<Integer> a = new Stack<Integer>();
		for(int i=0;i<10;i++){
			a.push(i);
		}
		for(int j=0;j<15;j++){
			try{
				System.out.println(a.pop());
			}catch(java.util.EmptyStackException e){
				System.out.println("Pila esta vacia");
				//e.printStackTrace();

			}
			
		}
	}
	
}