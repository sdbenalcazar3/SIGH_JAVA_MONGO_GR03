package edu.ec.monster.MONGODB_JAVA_GR03.modelo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "PEPER_PERSON")
public class Persona {

    @Id
    @NotBlank
    @Size(max = 6)
    private String codigoPersona;

    @Field("PEPER_CODEXT")
    @NotBlank
    @Size(max = 10)
    private String codigoExterno;

    @Field("PEPER_NOMBRE")
    @NotBlank
    @Size(max = 255)
    private String nombres;

    @Field("PEPER_FUNCIO")
    @NotBlank
    @Size(max = 255)
    private String funcion;

    @Field("PEPER_HABILI")
    @Size(max = 255)
    private String habilitacion;

    @Field("PEPER_ACTIVO")
    @NotNull
    private Boolean activo;

    @Field("PEPER_APELLI")
    @NotBlank
    @Size(max = 150)
    private String apellidos;

    @Field("PEPER_TIPDOC")
    @Size(max = 30)
    private String tipoDocumento;

    @Field("PEPER_NUMDOC")
    @Size(max = 30)
    private String numeroDocumento;

    @Field("PEPER_FECNAC")
    private LocalDate fechaNacimiento;

    @Field("PEPER_TELEFO")
    @Size(max = 30)
    private String telefono;

    @Indexed
    @Field("PEPER_CORREO")
    @Size(max = 150)
    private String correo;

    @DocumentReference
    @Field("PEGEN_CODIGO")
    private Genero genero;

    @DocumentReference
    @Field("PEEST_CODIGO")
    private EstadoCivil estadoCivil;

    @Indexed
    @DocumentReference
    @Field("PEDEP_CODIGO")
    @NotNull
    private Departamento departamento;

    @Indexed
    @DocumentReference
    @Field("PECAR_CODIGO")
    @NotNull
    private Cargo cargo;

    public Persona() {}

    public String getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(String value) { this.codigoPersona = value; }
    public String getCodigoExterno() { return codigoExterno; }
    public void setCodigoExterno(String value) { this.codigoExterno = value; }
    public String getNombres() { return nombres; }
    public void setNombres(String value) { this.nombres = value; }
    public String getFuncion() { return funcion; }
    public void setFuncion(String value) { this.funcion = value; }
    public String getHabilitacion() { return habilitacion; }
    public void setHabilitacion(String value) { this.habilitacion = value; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean value) { this.activo = value; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String value) { this.apellidos = value; }
    public String getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(String value) { this.tipoDocumento = value; }
    public String getNumeroDocumento() { return numeroDocumento; }
    public void setNumeroDocumento(String value) { this.numeroDocumento = value; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate value) { this.fechaNacimiento = value; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String value) { this.telefono = value; }
    public String getCorreo() { return correo; }
    public void setCorreo(String value) { this.correo = value; }
    public Genero getGenero() { return genero; }
    public void setGenero(Genero value) { this.genero = value; }
    public EstadoCivil getEstadoCivil() { return estadoCivil; }
    public void setEstadoCivil(EstadoCivil value) { this.estadoCivil = value; }
    public Departamento getDepartamento() { return departamento; }
    public void setDepartamento(Departamento value) { this.departamento = value; }
    public Cargo getCargo() { return cargo; }
    public void setCargo(Cargo value) { this.cargo = value; }
}
