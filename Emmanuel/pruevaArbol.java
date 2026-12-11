//Emmanuel roman bañuelos
/* Prueba el árbol binario: inserta valores, los imprime y busca el 15. */

public class pruevaArbol{
	public static void main(String[] args) {
		Arbol a = new Arbol();
		a.insertar(8);
		a.insertar(13);
		a.insertar(21);
		a.insertar(3);
		a.insertar(15);
		a.insertar(57);
		a.insertar(3);
		a.imprimir();
		System.out.println("El dato a buscar es 15 "+a.buscar(15));
	}//main
}