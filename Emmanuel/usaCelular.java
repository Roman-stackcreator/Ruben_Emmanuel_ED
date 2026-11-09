import java.util.TreeSet;

public class usaCelular {
    public static void main(String[] args) {
        Celular c=new Celular("Apple",2025);
        System.out.println(c);
        TreeSet<Celular> gusPhone=new TreeSet<>();
        gusPhone.add(c);
        gusPhone.add(new Celular("Samsung",2020));
        gusPhone.add(new Celular("Motorola","Verde",2025,false));
        gusPhone.add(new Celular("Apple","Verde",2025,false));
        System.out.println(gusPhone);




    }
}