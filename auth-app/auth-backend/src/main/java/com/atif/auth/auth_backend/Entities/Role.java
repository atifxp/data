package com.atif.auth.auth_backend.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@Builder
@NoArgsConstructor
@Entity
@Table(name = "user_roles")
public class Role {
    @Id
    private UUID id= UUID.randomUUID();
    @Column(unique = true, nullable = false)
    private String name;
}
