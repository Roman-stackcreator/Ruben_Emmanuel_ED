//Emmanuel roman bañuelos
/* Ordena una lista de 10 alumnos con MergeSort2 y muestra antes y después. */
import java.util.Arrays;

public class OrdenaAls {
    public static void main(String[] args) {
        Alumno[] als = { new Alumno(10, "Juan"), 
            new Alumno(11, "Uri"),
            new Alumno(12, "Emma"),
            new Alumno(13, "Vanessa"),
            new Alumno(14, "Andres"),
            new Alumno(10, "Tris"),
            new Alumno(11, "Aylin"),
            new Alumno(12, "Yesi"),
            new Alumno(13, "Aaron"),
            new Alumno(14, "Roberto"),
        };
        System.out.println(Arrays.toString(als));
        System.out.println();
        MergeSort2.merge(als, 0, als.length-1);
        System.out.println(Arrays.toString(als));


    }
}
