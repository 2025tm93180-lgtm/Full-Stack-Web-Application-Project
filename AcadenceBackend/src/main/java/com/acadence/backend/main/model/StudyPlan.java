package com.acadence.backend.main.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class StudyPlan {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private Long userId; private Long courseId; private LocalDate targetDate; private int dailyHours;
    @Column(length = 4000) private String planDetails;
}