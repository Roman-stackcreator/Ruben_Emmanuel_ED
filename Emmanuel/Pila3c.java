//Emmanuel roman bañuelos
/* Pila LIFO de enteros en arreglo de 100 posiciones: meter, sacar, ver tope y validar si está vacía. */
//vane
public class Pila3c{
	private int[]pila;
	private int tope;
	public static final int MAX=100;
	public Pila3c(){
		pila=new int[MAX];
		tope=-1;

	}
	public  void meter(int n) {
        // Validamos el desbordamiento antes de modificar el tope
        if (tope >= MAX - 1) {
            System.out.println("El carrito se lleno");
            return;
        }
        tope++;
        pila[tope] = n;
    }
	public  int sacar() {
		int n = -9999;
		if(estaVacio()) {
			System.out.println("La pila esta vacia");
			return n;
		}
		n=pila[tope];
		tope--;
		return n;
	}//metodo sacar
	public  int verTope() {
		int n = -9999;
		if(estaVacio()) {
			System.out.println("La pila esta vacia");
			return n;
		}
		n=pila[tope];
		return n;
	}//metodo tope
	public  boolean estaVacio() {
		// Retorno directo de la expresión booleana sin operador ternario
        return tope <= -1;
	}//metodo vacio?
}