package me.pruchafil.socnetwork.model.dto.get;

import java.time.LocalDateTime;

public class GetUserDetailedDto {
    Integer id;
    String username;
    String email;
    String password;
    LocalDateTime created;

    public GetUserDetailedDto(Integer id, String username, String email, String password, LocalDateTime created) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.created = created;
    }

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
}
