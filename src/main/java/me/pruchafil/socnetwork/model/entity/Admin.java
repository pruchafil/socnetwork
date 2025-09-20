package me.pruchafil.socnetwork.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "admin")
public class Admin {
    private Integer id;
    private User user;

    public Admin(Integer id) {
        this.id = id;
    }

    public Admin() {
    }

    @Id
    @SequenceGenerator(name = "SEQ_GEN", sequenceName = "admin_id_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_GEN")
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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
