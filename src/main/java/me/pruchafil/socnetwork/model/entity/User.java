package me.pruchafil.socnetwork.model.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "\"user\"", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"email"}, name = "uq_user_email"),
        @UniqueConstraint(columnNames = "username", name = "uq_user_username")
})
public class User {
    Integer id;
    String username;
    String email;
    String password;
    LocalDateTime created;
    Boolean inactive = Boolean.FALSE;

    Admin admin;

    public User(Integer id, String username, String email, String password, LocalDateTime created, Boolean inactive) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.created = created;
        this.inactive = inactive;
    }

    public User() {
    }

    @Id
    @SequenceGenerator(name = "SEQ_GEN", sequenceName = "user_id_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GEN")
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    @OneToOne(optional = true, mappedBy = "user")
    public Admin getAdmin() {
        return admin;
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }
}
