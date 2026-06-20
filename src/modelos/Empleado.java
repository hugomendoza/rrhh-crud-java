package modelos;

import java.time.LocalDate;

public class Empleado {
  private int id;
  private String primerNombre;
  private String segundoNombre;
  private String email;
  private LocalDate fechaNacimiento;
  private double sueldo;
  private int comision;
  private int cargoId;
  private int deptoId;
  private int gerenteId;

  public Empleado () {}

  public Empleado(
    int id,
    String primerNombre,
    String segundoNombre,
    String email,
    LocalDate fechaNacimiento,
    double sueldo,
    int comision,
    int cargoId,
    int deptoId,
    int gerenteId
  ) {
    this.id = id;
    this.primerNombre = primerNombre;
    this.segundoNombre = segundoNombre;
    this.email = email;
    this.fechaNacimiento = fechaNacimiento;
    this.sueldo = sueldo;
    this.comision = comision;
    this.cargoId = cargoId;
    this.deptoId = deptoId;
    this.gerenteId = gerenteId;
  }

  public int getId() {return id;}
  public void setId(int id) {this.id = id;}

  public String getPrimerNombre() {return primerNombre;}
  public void setPrimerNombre(String primerNombre) {this.primerNombre = primerNombre;}

  public String getSegundoNombre() {return segundoNombre;}
  public void setSegundoNombre(String segundoNombre) {this.segundoNombre = segundoNombre;}

  public String getEmail() {return email;}
  public void setEmail(String email) {this.email = email;}

  public LocalDate getFechaNacimiento() {return fechaNacimiento;}
  public void setFechaNacimiento(LocalDate fechaNacimiento) {this.fechaNacimiento = fechaNacimiento;}

  public double getSueldo() {return sueldo;}
  public void setSueldo(double sueldo) {this.sueldo = sueldo;}

  public int getComision() {return comision;}
  public void setComision(int comision) {this.comision = comision;}

  public int getCargoId() {return cargoId;}
  public void setCargoId(int cargoId) {this.cargoId = cargoId;}

  public int getDeptoId() {return deptoId;}
  public void setDeptoId(int deptoId) {this.deptoId = deptoId;}

  public int getGerenteId() {return gerenteId;}
  public void setGerenteId(int gerenteId) {this.gerenteId = gerenteId;}

  @Override
    public String toString() {
        return "Empleado{" +
                "id=" + id +
                ", primerNombre='" + primerNombre + '\'' +
                ", segundoNombre='" + segundoNombre + '\'' +
                ", email='" + email + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", sueldo=" + sueldo +
                ", comision=" + comision +
                ", cargoId=" + cargoId +
                ", deptoId=" + deptoId +
                ", gerenteId=" + gerenteId +
                '}';
    }
}
