package modelos;

public class Localizacion {
  private int id;
  private String direccion;
  private int ciudadId;

  public Localizacion() {}

  public Localizacion(int id, String direccion, int ciudadId) {
    this.id = id;
    this.direccion = direccion;
    this.ciudadId = ciudadId;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getDireccion() {
    return direccion;
  }

  public void setDireccion(String direccion) {
    this.direccion = direccion;
  }

  public int getCiudadId() {
    return ciudadId;
  }

  public void setCiudadId(int ciudadId) {
    this.ciudadId = ciudadId;
  }

  @Override
  public String toString() {
    return "Localizacion{" +
      "id=" + id +
      ", direccion='" + direccion + '\'' +
      ", ciudadId=" + ciudadId +
      '}';
  }
}
