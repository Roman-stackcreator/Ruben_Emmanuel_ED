//Emmanuel roman bañuelos
/* Prueba ArrayList y TreeSet: agrega, busca, elimina, ordena y muestra nombres. */
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedList;
import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;

public class PruebaArrayList{
	public static void main(String[] args) {
		ArrayList a = new ArrayList(); //Clasico
		Set<Character> b = new TreeSet<>(); // Clasico tipo IA
		//List c = new LinkedList();
		ArrayList <String> d = new ArrayList<String>(); // Generic especifico
		ArrayList <String> e = new ArrayList<>(); // Generico padre
		d.add("Yesi");
		d.add("Aileen");
		d.add("Jose Juan");
		d.add("Tristan");
		d.add("Lucia");
		d.add("Vanesa");
		d.add("Emmanuel");
		d.add("Fernando");
		d.add("Joshua");
		System.out.println(d);
		int pos=d.indexOf("Tristan");
		System.out.println("Tristan esta en la posicion "+pos);
		d.add(pos,"Uri");
		System.out.println(d);
		d.remove("Uri");
		d.remove(pos);
		d.remove("Fernando");
		System.out.println(d);
		String quien=d.get(4);
		System.out.println("El que esta en la 4 es "+quien);
		if (d.contains("Aaron")) {
			System.out.println("Si esta");
		}else{
			System.out.println("No esta");
		}
		System.out.println("Personas en la lista "+d.size());	
		for(String el:d){
			System.out.println(el);
		}
		Collections.sort(d);
		System.out.println(d);
		b.add('Y');
		b.add('A');
		b.add('J');
		b.add('T');
		b.add('L');
		b.add('V');
		b.add('E');
		b.add('F');
		b.add('J');
		System.out.println(b);
















	}
}