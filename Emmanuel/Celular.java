//Emmanuel roman bañuelos
/* Clase Celular (marca, modelo, color, touch) comparable por marca y modelo. */
public class Celular implements Comparable<Celular>{
	private String marca;
	private String color;
	private int modelo;
	private boolean touch;
	public Celular(String marca, int modelo,boolean touch, String color){
		this.marca= marca;
		this.modelo=modelo;
		this.touch=touch;
		this.color=color;
	}
	public Celular(String marca, int modelo){
		this(marca,modelo,true,"gris");
	}
	public String getColor(){
		return color;
	}
	public void setColor(String color){
		this.color=color;
	}
	public boolean isTouch(){
		return touch;
	}
	public void setTouch(boolean touch){
		this.touch=touch;
	}
	public String toString(){
		return "["+marca+"\t"+modelo+"\t"+color+"\t"+touch+"]";
	}

	public int compareTo(Celular otro){
		int result = this.marca.compareTo(otro.marca);
		if(result == 0){ 
			return otro.modelo - this.modelo;
		}
		return result;
	}









	
}