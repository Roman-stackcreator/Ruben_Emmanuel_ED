public class Celular implements Comparable<Celular>{
    private String marca;
    private String color;
    private int modelo;
    private boolean touch;

    public Celular(String marca, String color, int modelo, boolean touch) {
        this.marca = marca;
        this.color = color;
        this.modelo = modelo;
        this.touch = touch;
    }

    public Celular(String marca, int modelo) {
        this(marca, "Gris", modelo, true);
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public boolean isTouch() {
        return touch;
    }
    public void setTouch(boolean touch) {
        this.touch = touch;
    }
    public String toString() {
        return "[" + marca + "\t" + color + "\t" + modelo + "\t" + touch + "]";
    }
//tarea 
     @Override
    public int compareTo(Celular otro) {
        int porMarca = this.marca.compareTo(otro.marca);
        if (porMarca != 0) return porMarca;
        return Integer.compare(this.modelo, otro.modelo);
    }
}
