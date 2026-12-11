//Emmanuel roman bañuelos
/* Crea celulares y los guarda en un TreeSet ordenado para imprimirlos. */
import java.util.TreeSet;
public class UsaCelular{
	public static void main(String[] args) {
		Celular c = new Celular("apple",2026);
		System.out.println(c);
		TreeSet<Celular> gusPhone= new TreeSet<>();
		gusPhone.add(c);
		gusPhone.add(new Celular("Samsung",2031));
		gusPhone.add(new Celular("Motorola",2020,false,"azul")); 
		gusPhone.add(new Celular("apple",2025,false,"azul")); 
		
		System.out.println("------------------------------");
		for(Celular celu: gusPhone){
			System.out.println(celu);
		}

	}
}