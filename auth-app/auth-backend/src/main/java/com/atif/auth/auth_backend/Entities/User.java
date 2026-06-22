package com.atif.auth.auth_backend.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
// diff bw naming in entity and table
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "user_id")
    private UUID id;
    @Column(unique = true, length = 300)
    private String email;
    private String name;
    private String password;
    private String  image;

    private boolean isEnabled=true;
    @Column(nullable = false, updatable = false)
    private Instant createdAt;
    @Column(nullable = false)
    private Instant updatedAt;

    @Enumerated(EnumType.STRING)
    private Provider provider=Provider.LOCAL;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "user_roles" ,
            joinColumns= @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles= new HashSet<>();

    @PrePersist
    protected void onCreate(){
        Instant now = Instant.now();
        createdAt= now;
        updatedAt=now;
    }

    @PreUpdate
    protected void onUpdate(){
        Instant now= Instant.now();
        updatedAt =now;
    }
}
