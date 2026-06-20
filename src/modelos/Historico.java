package modelos;

import java.time.LocalDate;

public class Historico {
  private int id;
  private LocalDate fechaRetiro;
  private int cargoId;
  private int departamentoId;

  public Historico() {}

  public Historico(int id, LocalDate fechaRetiro, int cargoId, int departamentoId) {
    this.id = id;
    this.fechaRetiro = fechaRetiro;
    this.cargoId = cargoId;
    this.departamentoId = departamentoId;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public LocalDate getFechaRetiro() {
    return fechaRetiro;
  }

  public void setFechaRetiro(LocalDate fechaRetiro) {
    this.fechaRetiro = fechaRetiro;
  }

  public int getCargoId() {
    return cargoId;
  }

  public void setCargoId(int cargoId) {
    this.cargoId = cargoId;
  }

  public int getDepartamentoId() {
    return departamentoId;
  }

  public void setDepartamentoId(int departamentoId) {
    this.departamentoId = departamentoId;
  }

  @Override
  public String toString() {
    return "Historico{" +
      "id=" + id +
      ", fechaRetiro=" + fechaRetiro +
      ", cargoId=" + cargoId +
      ", departamentoId=" + departamentoId +
      '}';
  }
}
