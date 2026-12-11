//Emmanuel roman bañuelos
/* Pila LIFO de enteros en arreglo de 10 posiciones: meter, sacar, ver tope y validar si está vacía. */
//Aaron Poblano Saucedo
/*estructura de pila basada en arreglos con sus 
metodos correspondientes*/
public class MiPila {
	private static int tope=-1;
	private static int max=10;
	private static int[] pila = new int[max];

	public static void main(String[] args) {
		for(int i=1;i<=15;i++) {
			meter(i);
		}
		System.out.println(sacar());
		System.out.println(verTope());
		for(int i=1;i<=11;i++) {
			System.out.println(sacar());
		}
	}
	public static void meter(int n) {
        // Validamos el desbordamiento antes de modificar el tope
        if (tope >= max - 1) {
            System.out.println("El carrito se lleno");
            return;
        }
        tope++;
        pila[tope] = n;
    }
	public static int sacar() {
		int n = -9999;
		if(estaVacio()) {
			System.out.println("La pila esta vacia");
			return n;
		}
		n=pila[tope];
		tope--;
		return n;
	}//metodo sacar
	public static int verTope() {
		int n = -9999;
		if(estaVacio()) {
			System.out.println("La pila esta vacia");
			return n;
		}
		n=pila[tope];
		return n;
	}//metodo tope
	public static boolean estaVacio() {
		// Retorno directo de la expresión booleana sin operador ternario
        return tope <= -1;
	}//metodo vacio?
}