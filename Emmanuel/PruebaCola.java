//Emmanuel roman bañuelos
/* Prueba la cola: mete nombres, recorre, saca uno y consulta el frente. */
public class PruebaCola{
	public static void main(String[] args) {
		Cola c = new Cola();
		System.out.println("Esta vacia? "+c.isVacio());
		c.meter("Fernando");
		c.meter("Aaron");
		c.meter("Lucia");
		c.meter("Andres");
		c.meter("Vanessa");
		c.meter("Jose Juan");
		c.recorrer();
		System.out.println(c.sacar());
		c.recorrer();
		System.out.println(c.verFrente());
		

	}
}