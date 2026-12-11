//Emmanuel roman bañuelos
/* Usa una pila para verificar que paréntesis, corchetes y llaves estén balanceados. */
import java.util.Stack;
public class ChecaPares{
	public static void main(String[] args) {
		String cad1 = "{hola[adios(l)d]tristan}.";
		String cad2 = "{hola[adios(l]d)tristan}.";
		Stack <Character> pila = new Stack<>();
		verificarAgrupadores(cad1,pila);
		System.out.println("***********************");
		verificarAgrupadores(cad2,pila);
		}//main
		
		public static void verificarAgrupadores(String cad,Stack <Character> p){
			for (int i = 0;i < cad.length();i++){
				char a = cad.charAt(i);
				if (a == '{'|| a == '['|| a == '('){
					p.push(a);
					continue;
				}//if
				String msg= switch (a){
					case ')'-> (p.pop()!= '(')?"Error: se esperaba (":""; 
					case ']'-> (p.pop()!= '[')?"Error: se esperaba [":"";
					case '}'-> (p.pop()!= '{')?"Error: se esperaba {":"";
					default->"";
				 
				};//switch
				if(!msg.equals("")) System.out.println(msg);
				//System.out.println(cad.charAt(i));
			}//for
		}//metodo 
}