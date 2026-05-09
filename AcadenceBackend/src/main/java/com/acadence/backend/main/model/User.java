package com.acadence.backend.main.model;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name="users") @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String name; private String email; private String password; private String role;
    private String avatar; private String bio; private String title; private String specialization;
}