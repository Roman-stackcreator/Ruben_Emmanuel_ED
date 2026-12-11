//Emmanuel roman bañuelos
/* Prueba el árbol binario: inserta valores, los imprime y busca el 13. */
public class PruebaArbol{
    public static void main(String [] args){
        Arbol a = new Arbol();
        a.insert(8);
        a.insert(13);
        a.insert(21);
        a.insert(3);
        a.insert(15);
        a.insert(57);
        a.insert(13);
        
        a.imprimir();
        System.out.println("El dato a bucar es 13 "+ a.buscar(13));
    } // main
}