package edu.ec.monster.MONGODB_JAVA_GR03.modelo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.ReadOnlyProperty;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "SEUSU_USUARI")
public class Usuario {

    @Id
    @NotBlank
    @Size(max = 6)
    private String codigoUsuario;

    @Indexed(unique = true)
    @Field("SEUSU_USUARI")
    @NotBlank
    @Size(max = 255)
    private String usuario;

    @Field("SEUSU_HASHCL")
    @Size(max = 255)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String hashClave;

    @Field("SEUSU_INTFAL")
    @NotNull
    private Integer intentosFallidos;

    @Field("SEUSU_BLOHAS")
    private LocalDateTime bloqueoHasta;

    @Field("SEUSU_FECCRE")
    @NotNull
    private LocalDateTime fechaCreacion;

    @Field("SEUSU_FECMOD")
    private LocalDateTime fechaModificacion;

    @Field("SEUSU_PIEFIR")
    @Size(max = 200)
    private String pieFirma;

    @Indexed(unique = true)
    @DocumentReference
    @Field("PEPER_CODIGO")
    @NotNull
    private Persona persona;

    @DocumentReference
    @Field("SEEST_CODIGO")
    @NotNull
    private Estado estado;

    @ReadOnlyProperty
    @DocumentReference(lookup = "{ 'SEUSU_CODIGO': ?#{#self._id} }")
    private List<UsuPer> asignaciones = new ArrayList<>();

    public Usuario() {}

    public String getCodigoUsuario() { return codigoUsuario; }
    public void setCodigoUsuario(String value) { this.codigoUsuario = value; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String value) { this.usuario = value; }
    public String getHashClave() { return hashClave; }
    public void setHashClave(String value) { this.hashClave = value; }
    public Integer getIntentosFallidos() { return intentosFallidos; }
    public void setIntentosFallidos(Integer value) { this.intentosFallidos = value; }
    public LocalDateTime getBloqueoHasta() { return bloqueoHasta; }
    public void setBloqueoHasta(LocalDateTime value) { this.bloqueoHasta = value; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime value) { this.fechaCreacion = value; }
    public LocalDateTime getFechaModificacion() { return fechaModificacion; }
    public void setFechaModificacion(LocalDateTime value) { this.fechaModificacion = value; }
    public String getPieFirma() { return pieFirma; }
    public void setPieFirma(String value) { this.pieFirma = value; }
    public Persona getPersona() { return persona; }
    public void setPersona(Persona value) { this.persona = value; }
    public Estado getEstado() { return estado; }
    public void setEstado(Estado value) { this.estado = value; }
    public List<UsuPer> getAsignaciones() { return asignaciones; }
    public void setAsignaciones(List<UsuPer> asignaciones) { this.asignaciones = asignaciones == null ? new ArrayList<>() : asignaciones; }
}
