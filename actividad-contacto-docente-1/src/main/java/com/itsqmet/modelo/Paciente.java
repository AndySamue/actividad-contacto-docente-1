package com.itsqmet.modelo;

import jakarta.validation.constraints.*;
import lombok.NonNull;

public class Paciente {

    @NotBlank(message = "El nombre completo es obligatorio")
    @Size(min = 3, max = 50, message = "El nombre debe tener entre 3 y 50 caracteres")
    private String nombreCompleto;

    @NotBlank(message = "La cédula es obligatoria")
    @Pattern(regexp = "\\d{10}", message = "La cédula debe tener 10 números")
    private String cedula;

    @NotNull(message = "Fecha de nacimiento es requerida")
    private String fechaNacimiento;

    @Min(value = 0, message = "Edad mínima es 0")
    @Max(value = 120, message = "Edad máxima es 120")
    private int edad;

    @NotBlank(message = "Seleccione sexo")
    private String sexo;

    @Size(max = 100, message = "La dirección no puede superar los 100 caracteres")
    private String direccion;

    @Pattern(regexp = "\\d{10}", message = "Teléfono debe tener 10 números")
    private String telefono;

    @NotNull(message = "Indicar si tiene alergias")
    private Boolean tieneAlergias;

    @Size(max = 200, message = "Máximo 200 caracteres")
    private String descripcionAlergias;

    @NotNull(message = "Indicar si tiene enfermedades crónicas")
    private Boolean tieneEnfermedadesCronicas;

    @Size(max = 200, message = "Máximo 200 caracteres")
    private String descripcionEnfermedades;

    @Size(max = 200, message = "Máximo 200 caracteres")
    private String medicamentosActuales;

    @Size(max = 200, message = "Máximo 200 caracteres")
    private String cirugiasPrevias;

    @NotBlank(message = "Seleccione grupo sanguíneo")
    private String grupoSanguineo;

    @Size(max = 200, message = "Máximo 200 caracteres")
    private String vacunas;

    @NotBlank(message = "El nombre del contacto es obligatorio")
    @Size(min = 3, max = 50, message = "Nombre del contacto entre 3 y 50 caracteres")
    private String nombreContacto;

    @NotBlank(message = "El parentesco del contacto es obligatorio")
    @Size(min = 3, max = 50, message = "Parentesco entre 3 y 50 caracteres")
    private String parentescoContacto;

    @Pattern(regexp = "\\d{10}", message = "Teléfono de contacto debe tener 10 números")
    private String telefonoContacto;

    @Size(max = 300, message = "Máximo 300 caracteres")
    private String observaciones;

    public Paciente() {
    }

    public @NonNull String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(@NonNull String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public @NonNull String getCedula() {
        return cedula;
    }

    public void setCedula(@NonNull String cedula) {
        this.cedula = cedula;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public @NonNull String getSexo() {
        return sexo;
    }

    public void setSexo(@NonNull String sexo) {
        this.sexo = sexo;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Boolean getTieneAlergias() {
        return tieneAlergias;
    }

    public void setTieneAlergias(Boolean tieneAlergias) {
        this.tieneAlergias = tieneAlergias;
    }

    public String getDescripcionAlergias() {
        return descripcionAlergias;
    }

    public void setDescripcionAlergias(String descripcionAlergias) {
        this.descripcionAlergias = descripcionAlergias;
    }

    public Boolean getTieneEnfermedadesCronicas() {
        return tieneEnfermedadesCronicas;
    }

    public void setTieneEnfermedadesCronicas(Boolean tieneEnfermedadesCronicas) {
        this.tieneEnfermedadesCronicas = tieneEnfermedadesCronicas;
    }

    public String getDescripcionEnfermedades() {
        return descripcionEnfermedades;
    }

    public void setDescripcionEnfermedades(String descripcionEnfermedades) {
        this.descripcionEnfermedades = descripcionEnfermedades;
    }

    public String getMedicamentosActuales() {
        return medicamentosActuales;
    }

    public void setMedicamentosActuales(String medicamentosActuales) {
        this.medicamentosActuales = medicamentosActuales;
    }

    public String getCirugiasPrevias() {
        return cirugiasPrevias;
    }

    public void setCirugiasPrevias(String cirugiasPrevias) {
        this.cirugiasPrevias = cirugiasPrevias;
    }

    public @NonNull String getGrupoSanguineo() {
        return grupoSanguineo;
    }

    public void setGrupoSanguineo(@NonNull String grupoSanguineo) {
        this.grupoSanguineo = grupoSanguineo;
    }

    public String getVacunas() {
        return vacunas;
    }

    public void setVacunas(String vacunas) {
        this.vacunas = vacunas;
    }

    public @NonNull String getNombreContacto() {
        return nombreContacto;
    }

    public void setNombreContacto(@NonNull String nombreContacto) {
        this.nombreContacto = nombreContacto;
    }

    public @NonNull String getParentescoContacto() {
        return parentescoContacto;
    }

    public void setParentescoContacto(@NonNull String parentescoContacto) {
        this.parentescoContacto = parentescoContacto;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
