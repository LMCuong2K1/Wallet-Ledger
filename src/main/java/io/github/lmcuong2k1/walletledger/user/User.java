package io.github.lmcuong2k1.walletledger.user;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity(name = "User")
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "full_name",nullable = true,length = 100)
    private String fullName;

    @Column(name = "email",nullable = false,unique = true,length = 191)
    private String email;

    @Column(name = "password_hash",length = 60,nullable = false)
    private String passwordHash;

    @Column(name = "user_role",length = 20,nullable = false)
    @Enumerated(EnumType.STRING)
    private UserRole userRole = UserRole.USER;

    @Column(name = "status",length = 20)
    @Enumerated(EnumType.STRING)
    private UserStatus status = UserStatus.ACTIVE;

    @Column(name = "created_at")
    @CreationTimestamp
    private Instant createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private Instant updatedAt;

    @Column(name = "token_version")
    private int tokenVersion =0;

    public User(String fullName, String email, String passwordHash, UserRole userRole, UserStatus status, int tokenVersion) {
        this.fullName = fullName;
        this.email = email;
        this.passwordHash = passwordHash;
        this.userRole = userRole;
        this.status = status;
        this.tokenVersion = tokenVersion;
    }

    public User(String fullName, String email, String passwordHash, UserRole userRole) {
        this.fullName = fullName;
        this.email = email;
        this.passwordHash = passwordHash;
        this.userRole = userRole;
    }
    public User(String fullName, String email, String passwordHash) {
        this.fullName = fullName;
        this.email = email;
        this.passwordHash = passwordHash;
    }
    public User( String email, String passwordHash) {
        this.email = email;
        this.passwordHash = passwordHash;
    }
}
