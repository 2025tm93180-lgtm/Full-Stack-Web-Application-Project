package com.acadence.backend.main.model;
import jakarta.persistence.*;
import lombok.*;
@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Topic {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String name; private Long subjectId; private String status;
    private String videoUrl;
    private String notesUrl;
}