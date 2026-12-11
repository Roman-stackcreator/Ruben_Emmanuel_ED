//Emmanuel roman bañuelos
/* Cola FIFO de cadenas con nodos enlazados: meter, sacar, ver frente y recorrer. */
public class Cola{
	private String dato;
	private Cola primero,ultimo,adelante,atras;

	public Cola(){
		primero=null;
		ultimo=null;
	}
	public Cola(String dato){
		this.dato=dato;
		adelante=null;
		atras=null;
	}
	public boolean isVacio(){
		return primero==null;

	}
	public void meter(String dato){
		Cola nuevo= new Cola(dato);
		if(isVacio()){
			ultimo=nuevo;
			primero=nuevo;
		}else{
			nuevo.adelante=ultimo;
			ultimo.atras=nuevo;
			ultimo=nuevo;
		}
	}

	public String sacar(){
		if(isVacio()){
			return null;
		}
		String dato=primero.dato;
		Cola datofuera=primero;
		if(primero==ultimo){
			primero=null;
			ultimo=null;
		}else{
			primero=primero.atras;
			primero.adelante=null;
		}
		datofuera.adelante=null;
		datofuera.atras=null;
		return dato;
	}

	public String verFrente(){
		if(!isVacio()){
			return primero.dato;
		}
		return null;
	}
	public void recorrer(){
		if (isVacio()) {
			System.out.println("Esta vacia");
		return;	
		}
		Cola actual=primero;
		while(actual!=null){
			System.out.print(actual.dato+"\t");
			actual=actual.atras;
		}
		System.out.println();
	}
}








