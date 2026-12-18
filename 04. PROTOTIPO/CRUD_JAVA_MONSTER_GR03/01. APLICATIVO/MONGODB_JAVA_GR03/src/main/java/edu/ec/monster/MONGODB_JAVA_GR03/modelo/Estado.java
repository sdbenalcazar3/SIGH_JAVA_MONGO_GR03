package edu.ec.monster.MONGODB_JAVA_GR03.modelo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "SEEST_ESTADO")
public class Estado {

    @Id
    @NotBlank
    @Size(max = 1)
    private String codigoEstado;

    @Field("SEEST_NOMBRE")
    @NotBlank
    @Size(max = 100)
    private String nombre;

    @Field("SEEST_ACTIVO")
    @NotNull
    private Boolean activo;

    public Estado() {}

    public Estado(String codigoEstado, String nombre, Boolean activo) {
        this.codigoEstado = codigoEstado;
        this.nombre = nombre;
        this.activo = activo;
    }

    public String getCodigoEstado() { return codigoEstado; }
    public void setCodigoEstado(String value) { this.codigoEstado = value; }
    public String getNombre() { return nombre; }
    public void setNombre(String value) { this.nombre = value; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean value) { this.activo = value; }
}
