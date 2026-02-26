package com.example.FocusProBackEnd_VF.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    private String password;

    @Column(name = "screen_time_is_permitted")
    private Boolean screenTimeIsPermitted = false;

    @Column(name = "is_google_user")
    private Boolean isGoogleUser = false;

    @Column(precision = 10, scale = 2)
    private Double score = 0.0;

    @Column(name = "latest_sign_in")
    private LocalDateTime latestSignIn;

    @Column(name = "sign_up_date")
    private LocalDateTime signUpDate = LocalDateTime.now();

    @Column(name = "latest_test_date")
    private LocalDateTime latestTestDate;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();
}