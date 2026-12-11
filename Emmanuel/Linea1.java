//Emmanuel roman bañuelos
/* Cola FIFO de enteros en arreglo fijo: meter, sacar, ver frente, buscar y recorrer. */
public class Linea1 {
	private static int []linea;
	private static  int idxF = -1;
	private static final int MAX = 100;

	public static void main(String[] args) {
		linea = new int [MAX];
		meter(10);
		meter(5);
		meter(31);
		meter(88);
		meter(100);
		recorre();
		System.out.println(sacar());
		recorre();
		System.out.println(sacar());
		recorre();
		recorre();
		
	}

	public static boolean estaVacia() {
		return idxF<0;
	}

	public static boolean estaFull() {
		return idxF==(MAX-1);
	}

	public static void meter(int n) {
		if(!estaFull()) {
			idxF++;
			linea[idxF]=n;
		}
	}

	public static int sacar() {
		int n=9999;
		if(estaVacia()){
			return n;
		}
		n=linea[0];
		for (int i=0;i<idxF ;i++ ) {
			linea[i]=linea[i+1];
			
		}
		idxF--;

		return n;

	}
	public static int frente() {
		return (estaVacia())? 9999:linea[0];

	}
	public static int buscar(int e){
		for (int i=0;i<=idxF ;i++ ) {
			if (linea[i]==e){
				return i;
			}
			
		} 
		return -1;

	}
	public static void recorre(){
		for (int i=0;i<=idxF ;i++ ) {
			System.out.print(linea[i]+"\t");
			
		}
		System.out.println();
	}
}







