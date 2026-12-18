package edu.ec.monster.MONGODB_JAVA_GR03.modelo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "PEGEN_GENERO")
public class Genero {

    @Id
    @NotBlank
    @Size(max = 1)
    private String codigoGenero;

    @Field("PEGEN_NOMBRE")
    @NotBlank
    @Size(max = 100)
    private String nombre;

    @Field("PEGEN_ACTIVO")
    @NotNull
    private Boolean activo;

    public Genero() {}

    public Genero(String codigoGenero, String nombre, Boolean activo) {
        this.codigoGenero = codigoGenero;
        this.nombre = nombre;
        this.activo = activo;
    }

    public String getCodigoGenero() { return codigoGenero; }
    public void setCodigoGenero(String value) { this.codigoGenero = value; }
    public String getNombre() { return nombre; }
    public void setNombre(String value) { this.nombre = value; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean value) { this.activo = value; }
}
