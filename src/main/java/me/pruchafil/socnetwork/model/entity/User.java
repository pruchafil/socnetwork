package me.pruchafil.socnetwork.model.entity;

import java.time.LocalDateTime;

public class User {
    Integer id;
    String username;
    String email;
    String password;
    LocalDateTime created;
    Boolean inactive = Boolean.FALSE;

    public User(Integer id, String username, String email, String password, LocalDateTime created, Boolean inactive) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.created = created;
        this.inactive = inactive;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public Boolean getInactive() {
        return inactive;
    }

    public void setInactive(Boolean inactive) {
        this.inactive = inactive;
    }

    public Integer getId() {
        return id;
    }
}
