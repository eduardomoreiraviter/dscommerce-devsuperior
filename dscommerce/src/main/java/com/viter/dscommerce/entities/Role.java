package com.viter.dscommerce.entities;

import jakarta.persistence.*;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;

import java.util.Objects;

@SuppressWarnings("serial")
@Entity
@Table(name = "tb_role")
public class Role implements GrantedAuthority {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String authrity;

    public Role() {
    }

    public Role(Long id, String authrity) {
        this.id = id;
        this.authrity = authrity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAuthrity() {
        return authrity;
    }

    public void setAuthrity(String authrity) {
        this.authrity = authrity;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Role role = (Role) o;
        return Objects.equals(authrity, role.authrity);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(authrity);
    }

    @Override
    public @Nullable String getAuthority() {
        return "";
    }
}
