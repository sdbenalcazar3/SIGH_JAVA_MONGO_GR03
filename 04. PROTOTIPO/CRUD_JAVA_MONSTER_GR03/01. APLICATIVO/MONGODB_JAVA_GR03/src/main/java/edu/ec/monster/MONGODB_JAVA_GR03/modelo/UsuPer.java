package edu.ec.monster.MONGODB_JAVA_GR03.modelo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "SEUXP_USUPER")
public class UsuPer {

    @Id
    @NotBlank
    @Size(max = 6)
    private String codigoAsignacion;

    @Field("SEUXP_DESDE")
    @NotNull
    private LocalDateTime desde;

    @Field("SEUXP_HASTA")
    private LocalDateTime hasta;

    @Field("SEUXP_AMBITO")
    @NotBlank
    @Size(max = 255)
    private String ambito;

    @Field("SEUXP_VIGENT")
    @NotNull
    private Boolean vigente;

    @JsonIgnore
    @Indexed
    @DocumentReference(lazy = true)
    @Field("SEUSU_CODIGO")
    @NotNull
    private Usuario usuario;

    @Indexed
    @DocumentReference
    @Field("SEPER_CODIGO")
    @NotNull
    private Perfil perfil;

    @JsonIgnore
    @DocumentReference(lazy = true)
    @Field("SEUSU_CODIGO_ASIGNA")
    @NotNull
    private Usuario asignadoPor;

    public UsuPer() {}

    public String getCodigoAsignacion() { return codigoAsignacion; }
    public void setCodigoAsignacion(String value) { this.codigoAsignacion = value; }
    public LocalDateTime getDesde() { return desde; }
    public void setDesde(LocalDateTime value) { this.desde = value; }
    public LocalDateTime getHasta() { return hasta; }
    public void setHasta(LocalDateTime value) { this.hasta = value; }
    public String getAmbito() { return ambito; }
    public void setAmbito(String value) { this.ambito = value; }
    public Boolean getVigente() { return vigente; }
    public void setVigente(Boolean value) { this.vigente = value; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario value) { this.usuario = value; }
    public Perfil getPerfil() { return perfil; }
    public void setPerfil(Perfil value) { this.perfil = value; }
    public Usuario getAsignadoPor() { return asignadoPor; }
    public void setAsignadoPor(Usuario value) { this.asignadoPor = value; }
}
