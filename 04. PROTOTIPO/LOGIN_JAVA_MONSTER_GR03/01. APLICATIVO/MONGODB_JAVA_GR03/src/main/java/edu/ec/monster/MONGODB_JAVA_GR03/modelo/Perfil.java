package edu.ec.monster.MONGODB_JAVA_GR03.modelo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.ReadOnlyProperty;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "SEPER_PERFIL")
public class Perfil {

    @Id
    @NotBlank
    @Size(max = 3)
    private String codigoPerfil;

    @Field("SEPER_NOMBRE")
    @NotBlank
    @Size(max = 255)
    private String nombre;

    @Field("SEPER_ACTIVO")
    @NotNull
    private Boolean activo;

    @Field("SEPER_DESCRI")
    private String descripcion;

    @Field("SEPER_OBSERV")
    private String observaciones;

    @DocumentReference
    @Field("SEEST_CODIGO")
    @NotNull
    private Estado estado;

    @ReadOnlyProperty
    @DocumentReference(lookup = "{ 'SEPER_CODIGO': ?#{#self._id} }")
    private List<OpcPer> permisos = new ArrayList<>();

    public Perfil() {}

    public String getCodigoPerfil() { return codigoPerfil; }
    public void setCodigoPerfil(String value) { this.codigoPerfil = value; }
    public String getNombre() { return nombre; }
    public void setNombre(String value) { this.nombre = value; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean value) { this.activo = value; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String value) { this.descripcion = value; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String value) { this.observaciones = value; }
    public Estado getEstado() { return estado; }
    public void setEstado(Estado value) { this.estado = value; }
    public List<OpcPer> getPermisos() { return permisos; }
    public void setPermisos(List<OpcPer> permisos) { this.permisos = permisos == null ? new ArrayList<>() : permisos; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Perfil other)) return false;
        return Objects.equals(codigoPerfil, other.codigoPerfil);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codigoPerfil);
    }
}
