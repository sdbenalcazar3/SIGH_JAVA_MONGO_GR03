package edu.ec.monster.MONGODB_JAVA_GR03.modelo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "PEEST_ESTADO")
public class EstadoCivil {

    @Id
    @NotBlank
    @Size(max = 1)
    private String codigoEstadoCivil;

    @Field("PEEST_NOMBRE")
    @NotBlank
    @Size(max = 100)
    private String nombre;

    @Field("PEEST_ACTIVO")
    @NotNull
    private Boolean activo;

    public EstadoCivil() {}

    public EstadoCivil(String codigoEstadoCivil, String nombre, Boolean activo) {
        this.codigoEstadoCivil = codigoEstadoCivil;
        this.nombre = nombre;
        this.activo = activo;
    }

    public String getCodigoEstadoCivil() { return codigoEstadoCivil; }
    public void setCodigoEstadoCivil(String value) { this.codigoEstadoCivil = value; }
    public String getNombre() { return nombre; }
    public void setNombre(String value) { this.nombre = value; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean value) { this.activo = value; }
}
