package edu.ec.monster.MONGODB_JAVA_GR03.modelo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "PECAR_CARGO")
public class Cargo {

    @Id
    @NotBlank
    @Size(max = 3)
    private String codigoCargo;

    @Field("PECAR_NOMBRE")
    @NotBlank
    @Size(max = 100)
    private String nombre;

    @Field("PECAR_ACTIVO")
    @NotNull
    private Boolean activo;

    public Cargo() {}

    public Cargo(String codigoCargo, String nombre, Boolean activo) {
        this.codigoCargo = codigoCargo;
        this.nombre = nombre;
        this.activo = activo;
    }

    public String getCodigoCargo() { return codigoCargo; }
    public void setCodigoCargo(String value) { this.codigoCargo = value; }
    public String getNombre() { return nombre; }
    public void setNombre(String value) { this.nombre = value; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean value) { this.activo = value; }
}
