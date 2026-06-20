package modelos;

public class Departamento {
  private int id;
  private String nombre;
  private int localizacionId;

  public Departamento() {}

  public Departamento(int id, String nombre, int localizacionId) {
    this.id = id;
    this.nombre = nombre;
    this.localizacionId = localizacionId;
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

  public int getLocalizacionId() {
    return localizacionId;
  }

  public void setLocalizacionId(int localizacionId) {
    this.localizacionId = localizacionId;
  }

  @Override
  public String toString() {
    return "Departamento{" +
      "id=" + id +
      ", nombre='" + nombre + '\'' +
      ", localizacionId=" + localizacionId +
      '}';
  }
}
