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

@Document(collection = "SEOXP_OPCPER")
public class OpcPer {

    @Id
    @NotBlank
    @Size(max = 6)
    private String codigoPermiso;

    @Field("SEOXP_AMBITO")
    @NotBlank
    @Size(max = 255)
    private String ambito;

    @Field("SEOXP_VIGENT")
    @NotNull
    private Boolean vigente;

    @Field("SEOXP_DESDE")
    @NotNull
    private LocalDateTime desde;

    @Field("SEOXP_HASTA")
    private LocalDateTime hasta;

    @JsonIgnore
    @Indexed
    @DocumentReference(lazy = true)
    @Field("SEPER_CODIGO")
    @NotNull
    private Perfil perfil;

    @Indexed
    @DocumentReference
    @Field("SEOPC_CODIGO")
    @NotNull
    private Opcion opcion;

    @JsonIgnore
    @DocumentReference(lazy = true)
    @Field("SEUSU_CODIGO")
    @NotNull
    private Usuario concedidoPor;

    public OpcPer() {}

    public String getCodigoPermiso() { return codigoPermiso; }
    public void setCodigoPermiso(String value) { this.codigoPermiso = value; }
    public String getAmbito() { return ambito; }
    public void setAmbito(String value) { this.ambito = value; }
    public Boolean getVigente() { return vigente; }
    public void setVigente(Boolean value) { this.vigente = value; }
    public LocalDateTime getDesde() { return desde; }
    public void setDesde(LocalDateTime value) { this.desde = value; }
    public LocalDateTime getHasta() { return hasta; }
    public void setHasta(LocalDateTime value) { this.hasta = value; }
    public Perfil getPerfil() { return perfil; }
    public void setPerfil(Perfil value) { this.perfil = value; }
    public Opcion getOpcion() { return opcion; }
    public void setOpcion(Opcion value) { this.opcion = value; }
    public Usuario getConcedidoPor() { return concedidoPor; }
    public void setConcedidoPor(Usuario value) { this.concedidoPor = value; }
}
