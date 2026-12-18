package edu.ec.monster.MONGODB_JAVA_GR03.modelo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "SESIS_SISTEM")
public class Sistema {

    @Id
    @NotBlank
    @Size(max = 2)
    private String codigoSistema;

    @Field("SESIS_NOMBRE")
    @NotBlank
    @Size(max = 100)
    private String nombre;

    @Field("SESIS_ACTIVO")
    @NotNull
    private Boolean activo;

    public Sistema() {}

    public Sistema(String codigoSistema, String nombre, Boolean activo) {
        this.codigoSistema = codigoSistema;
        this.nombre = nombre;
        this.activo = activo;
    }

    public String getCodigoSistema() { return codigoSistema; }
    public void setCodigoSistema(String value) { this.codigoSistema = value; }
    public String getNombre() { return nombre; }
    public void setNombre(String value) { this.nombre = value; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean value) { this.activo = value; }
}
