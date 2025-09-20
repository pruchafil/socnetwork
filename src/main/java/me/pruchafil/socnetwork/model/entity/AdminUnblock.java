package me.pruchafil.socnetwork.model.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity(name = "admin_unblock")
public class AdminUnblock {
    private Integer id;
    private String reason;
    private LocalDateTime created = LocalDateTime.now();
    private Admin admin;
    private User user;

    public AdminUnblock() {
    }

    public AdminUnblock(Integer id, String reason, LocalDateTime created) {
        this.id = id;
        this.reason = reason;
        this.created = created;
    }

    @Id
    @SequenceGenerator(name = "SEQ_GEN", sequenceName = "admin_unblock_id_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GEN")
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    @OneToOne
    @JoinColumn(name = "admin_id")
    public Admin getAdmin() {
        return admin;
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

    @OneToOne(optional = false)
    @JoinColumn(name = "user_id")
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
