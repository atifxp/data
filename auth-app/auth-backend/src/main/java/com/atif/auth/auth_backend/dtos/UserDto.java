package com.atif.auth.auth_backend.dtos;

import com.atif.auth.auth_backend.Entities.Provider;
import com.atif.auth.auth_backend.Entities.Role;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    private UUID id;
    private String email;
    private String name;
    private String password;
    private String  image;

    private boolean isEnabled=true;
    private Instant createdAt;
    private Instant updatedAt;

    private Provider provider=Provider.LOCAL;
    private Set<RoleDto> roles= new HashSet<>();

}
