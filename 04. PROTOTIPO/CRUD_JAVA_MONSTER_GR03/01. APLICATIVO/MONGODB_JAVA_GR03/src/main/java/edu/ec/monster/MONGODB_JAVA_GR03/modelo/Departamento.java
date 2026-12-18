package edu.ec.monster.MONGODB_JAVA_GR03.modelo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "PEDEP_DEPART")
public class Departamento {

    @Id
    @NotBlank
    @Size(max = 3)
    private String codigoDepartamento;

    @Field("PEDEP_NOMBRE")
    @NotBlank
    @Size(max = 100)
    private String nombre;

    @Field("PEDEP_ACTIVO")
    @NotNull
    private Boolean activo;

    public Departamento() {}

    public Departamento(String codigoDepartamento, String nombre, Boolean activo) {
        this.codigoDepartamento = codigoDepartamento;
        this.nombre = nombre;
        this.activo = activo;
    }

    public String getCodigoDepartamento() { return codigoDepartamento; }
    public void setCodigoDepartamento(String value) { this.codigoDepartamento = value; }
    public String getNombre() { return nombre; }
    public void setNombre(String value) { this.nombre = value; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean value) { this.activo = value; }
}
