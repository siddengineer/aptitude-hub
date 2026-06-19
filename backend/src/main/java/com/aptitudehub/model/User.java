package com.aptitudehub.model;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Field named 'uname' to avoid any clash; getUsername() returns it
    @Column(name = "username", nullable = false, unique = true)
    private String uname;

    @Column(nullable = false, unique = true)
    private String email;

    // Field named 'upassword' to avoid clash with getPassword()
    @Column(name = "password", nullable = false)
    private String upassword;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public User() {}

    @PrePersist
    public void prePersist() { this.createdAt = LocalDateTime.now(); }

    /* ---------- plain getters / setters ---------- */
    public Long getId()                  { return id; }
    public void setId(Long id)           { this.id = id; }

    public String getUname()             { return uname; }
    public void setUname(String v)       { this.uname = v; }

    public String getEmail()             { return email; }
    public void setEmail(String v)       { this.email = v; }

    public String getUpassword()         { return upassword; }
    public void setUpassword(String v)   { this.upassword = v; }

    public LocalDateTime getCreatedAt()  { return createdAt; }
    public void setCreatedAt(LocalDateTime v) { this.createdAt = v; }

    /* ---------- UserDetails ---------- */
    @Override public String getUsername()  { return uname; }
    @Override public String getPassword()  { return upassword; }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }
    @Override public boolean isAccountNonExpired()     { return true; }
    @Override public boolean isAccountNonLocked()      { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled()               { return true; }

    /* ---------- builder ---------- */
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String uname, email, upassword;

        public Builder username(String v) { this.uname = v;     return this; }
        public Builder email(String v)    { this.email = v;     return this; }
        public Builder password(String v) { this.upassword = v; return this; }

        public User build() {
            User u = new User();
            u.uname = uname;
            u.email = email;
            u.upassword = upassword;
            return u;
        }
    }
}
