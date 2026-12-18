package edu.ec.monster.MONGODB_JAVA_GR03.modelo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "SEOPC_OPCION")
public class Opcion {

    @Id
    @NotBlank
    @Size(max = 3)
    private String codigoOpcion;

    @Field("SEOPC_MODULO")
    @NotBlank
    @Size(max = 255)
    private String modulo;

    @Field("SEOPC_OPERAC")
    @NotBlank
    @Size(max = 255)
    private String operacion;

    @Field("SEOPC_ACTIVO")
    @NotNull
    private Boolean activo;

    @Field("SEOPC_NOMBRE")
    @NotBlank
    @Size(max = 100)
    private String nombre;

    @Field("SEOPC_DESCRI")
    private String descripcion;

    @DocumentReference
    @Field("SESIS_CODIGO")
    @NotNull
    private Sistema sistema;

    @DocumentReference
    @Field("SEEST_CODIGO")
    @NotNull
    private Estado estado;

    public Opcion() {}

    public String getCodigoOpcion() { return codigoOpcion; }
    public void setCodigoOpcion(String value) { this.codigoOpcion = value; }
    public String getModulo() { return modulo; }
    public void setModulo(String value) { this.modulo = value; }
    public String getOperacion() { return operacion; }
    public void setOperacion(String value) { this.operacion = value; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean value) { this.activo = value; }
    public String getNombre() { return nombre; }
    public void setNombre(String value) { this.nombre = value; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String value) { this.descripcion = value; }
    public Sistema getSistema() { return sistema; }
    public void setSistema(Sistema value) { this.sistema = value; }
    public Estado getEstado() { return estado; }
    public void setEstado(Estado value) { this.estado = value; }
}
