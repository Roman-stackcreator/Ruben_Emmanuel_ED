//Emmanuel roman bañuelos
/* Árbol binario de búsqueda de enteros: inserta, busca e imprime en orden. */
class Nodo {
	int dato;
	Nodo izq,der;
	public Nodo(int dato){
		this.dato=dato;
		this.izq=null;
		this.der=null;
	} 
} 


public class Arbol{
	private Nodo raiz;
	public Arbol(){
		raiz = null;
	}
	public boolean estaVacio(){
		return raiz==null;
	}
	public boolean insert(int dato){
		if(estaVacio()){
			raiz=new Nodo(dato);
			return true;
		}
		return insertRecur(raiz,dato);
	}
	public boolean insertRecur(Nodo actu,int dato){
		if(actu.dato==dato){
			return false;
		}
		if(dato<actu.dato) {
			if(actu.izq==null) {
				actu.izq=new Nodo(dato);
				return true;
			}//izq nulo
			insertRecur(actu.izq,dato);
		}//mas chico
		else {
			if(actu.der==null) {
				actu.der=new Nodo(dato);
				return true;
			}//der nula
			insertRecur(actu.der,dato);
		}
		return false;
	}

	public void imprimir() {
		if(estaVacio()) {
			System.out.println("Esta vacio el arbol");
			return;
		}
		imprimirRec(raiz);
	} // imprimir

	private void imprimirRec(Nodo actual){
		if (actual == null) {
			return ;
		}

		imprimirRec(actual.izq);
		System.out.println(actual.dato);
		imprimirRec(actual.der);
	} // imprimirRec
	public boolean buscar (int dato){
		if (estaVacio()){
			return false;
		}
		return buscarRecur(raiz,dato);
	}
	private boolean buscarRecur(Nodo actual,int dato){
		if (actual==null){
			return false;
		}
		if (dato==actual.dato){
			return true;
		}
		if (dato<actual.dato){
			return buscarRecur(actual.izq, dato);
		}else{
			return buscarRecur(actual.der, dato);
		}
		
	}
}












