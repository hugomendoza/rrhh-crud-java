package modelos;

public class Cargo {
  private int id;
  private String nombre;
  private double sueldoMinimo;
  private double sueldoMaximo;

  public Cargo() {}

  public Cargo(int id, String nombre, double sueldoMinimo, double sueldoMaximo) {
    this.id = id;
    this.nombre = nombre;
    this.sueldoMinimo = sueldoMinimo;
    this.sueldoMaximo = sueldoMaximo;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public double getSueldoMinimo() {
    return sueldoMinimo;
  }

  public void setSueldoMinimo(double sueldoMinimo) {
    this.sueldoMinimo = sueldoMinimo;
  }

  public double getSueldoMaximo() {
    return sueldoMaximo;
  }

  public void setSueldoMaximo(double sueldoMaximo) {
    this.sueldoMaximo = sueldoMaximo;
  }

  @Override
  public String toString() {
    return "Cargo{" +
      "id=" + id +
      ", nombre='" + nombre + '\'' +
      ", sueldoMinimo=" + sueldoMinimo +
      ", sueldoMaximo=" + sueldoMaximo +
      '}';
  }
}
