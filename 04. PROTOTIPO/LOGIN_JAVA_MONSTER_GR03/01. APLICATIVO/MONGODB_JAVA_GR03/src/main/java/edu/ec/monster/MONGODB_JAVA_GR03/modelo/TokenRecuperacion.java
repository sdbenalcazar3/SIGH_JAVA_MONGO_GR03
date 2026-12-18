package edu.ec.monster.MONGODB_JAVA_GR03.modelo;

import java.time.LocalDateTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "SETOK_RECUPE")
public class TokenRecuperacion {

    @Id
    private String codigo;

    @Indexed(unique = true)
    @Field("SETOK_TOKEN")
    private String token;

    @Field("SETOK_FECCRE")
    private LocalDateTime fechaCreacion;

    @Field("SETOK_EXPIRA")
    private LocalDateTime expira;

    @Field("SETOK_USADO")
    private Boolean usado;

    @Indexed
    @DocumentReference
    @Field("SEUSU_CODIGO")
    private Usuario usuario;

    public TokenRecuperacion() {}

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    public LocalDateTime getExpira() { return expira; }
    public void setExpira(LocalDateTime expira) { this.expira = expira; }
    public Boolean getUsado() { return usado; }
    public void setUsado(Boolean usado) { this.usado = usado; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
}
