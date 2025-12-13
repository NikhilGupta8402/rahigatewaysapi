package com.rahigatewaysapi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "request_callback")
public class RequestCallback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    private String email;

    private String phone;

    @Column(length = 1000)
    private String message;

    // ---- RELATION: Many callbacks → One package ----
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "package_id")
    private PackageEntity pkg;

    // ---------- getters/setters ----------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public PackageEntity getPkg() {
        return pkg;
    }

    public void setPkg(PackageEntity pkg) {
        this.pkg = pkg;
    }
}
