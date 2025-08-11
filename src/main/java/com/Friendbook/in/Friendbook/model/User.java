package com.Friendbook.in.Friendbook.model;




import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;


    @Entity
    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    @EntityListeners(AuditingEntityListener.class)
    @Table(name = "users")
    public class User {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String fullName;

        @Column(unique = true, nullable = false)
        private String username;

        private String password;

        private String email;

        private String bio;

        private String profilePictureUrl;

        @Builder.Default
        private Boolean isPrivate = false;

        @CreatedDate
        @Column(updatable = false)
        private LocalDateTime createdAt;


    }


