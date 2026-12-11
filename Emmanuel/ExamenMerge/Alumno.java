//Emmanuel roman bañuelos
/* Clase Alumno (control y nombre) comparable, con hashCode y equals. */
public class Alumno implements Comparable<Alumno> {
    private int control;
    private String nombre;
    
    public Alumno(int control, String nombre) {
        this.control = control;
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "[" + control + "\t" + nombre + "]";
    }
    @Override
    public int compareTo(Alumno otro){
        if(this.control < otro.control){
            return  -1;
        }
        if(this.control > otro.control){
            return 1;
        }
        return this.nombre.compareTo(otro.nombre);
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = prime *control;
        result += ((nombre == null) ? 0 : nombre.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Alumno other = (Alumno) obj;
        if (control != other.control)
            return false;
        if (nombre == null) {
            if (other.nombre != null)
                return false;
        } else if (!nombre.equals(other.nombre))
            return false;
        return true;
    }
    
}
