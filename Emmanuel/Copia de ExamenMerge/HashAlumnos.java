//Emmanuel roman bañuelos
/* Guarda alumnos en un HashSet para evitar duplicados e imprime el conjunto. */
import java.util.HashSet;

public class HashAlumnos {
    public static void main(String[] args) {
        HashSet <Alumno> hAlumnos=new HashSet<>();
        Alumno a1 = new Alumno(15, "emmanuel");
        hAlumnos.add(a1);
        hAlumnos.add(new Alumno(51, "vanessa"));
        hAlumnos.add(new Alumno(45, "andres"));
        hAlumnos.add(new Alumno(33, "aaron"));
        hAlumnos.add(new Alumno(67, "uri"));
        hAlumnos.add(new Alumno(80, "jose juan"));
        hAlumnos.add(new Alumno(91, "lucia"));
        hAlumnos.add(new Alumno(33, "aaron"));
        System.out.println(hAlumnos);

    }
}
