//Emmanuel roman bañuelos
/* Lee 10 nombres en una pila y muestra en mayúsculas solo los que empiezan con vocal. */
import java.util.Stack;
import java.util.Scanner;
public class PilaNombres{
	public static void main(String[] args) {
		Scanner in = new Scanner (System.in);
		Stack<String> pNombres = new Stack<String> ();	

		for (int i = 0; i < 10 ; i++) {
			System.out.print("Ingresa el nombre" + i + ": ");
			String nom = in.next();
			pNombres.push(nom);
		}

		System.out.println(pNombres);

		while(!pNombres.empty()){
			String n = pNombres.pop().toUpperCase();
			//String a = n.charAt(0) + ""; 
			if (n.startsWith("A") || n.startsWith("E")
				|| n.startsWith("I") || n.startsWith("O") 
				|| n.startsWith("U")) {
				System.out.println(n);
			} 
		} // while
		
	} // Fin del main
} // Fin de la clase