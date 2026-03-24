package com.test.model;

import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonProperty;

public class User {

    // identificador único del usuario
    private UUID id;

    // correo del usuario (no validé formato aquí, lo manejo en service)
    private String email;

    // nombre básico
    private String name;

    // teléfono, se valida en el service
    private String phone;

    // password no debe mostrarse en la respuesta
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    // RFC (taxId), validado en service
    private String taxId;

    // fecha de creación (se genera automáticamente)
    private String createdAt;

    // constructor vacío necesario para requests POST 
    public User() {
    }

    // constructor completo (lo uso para datos iniciales en memoria)
    public User(UUID id, String email, String name, String phone, String password, String taxId, String createdAt) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.phone = phone;
        this.password = password;
        this.taxId = taxId;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    // aunque no se expone en JSON, sí se guarda internamente
    public void setPassword(String password) {
        this.password = password;
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    // est fecha realmente se asigna en el service, no aquí
    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}