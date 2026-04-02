package com.inventory.inventory.model;

import java.sql.Date;
import com.inventory.inventory.enums.UserStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String password;
    @ManyToOne
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;
    @ManyToOne
    @JoinColumn(name = "branchid", nullable = false)
    private Branches branch;
    @Enumerated(EnumType.STRING)
    private UserStatus status;
    private Integer loginattempts;
    private Date lastactivity;

}
