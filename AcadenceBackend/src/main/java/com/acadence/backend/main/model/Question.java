package com.acadence.backend.main.model;
import jakarta.persistence.*;
import lombok.*;
@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Question {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private Long topicId; private String questionText;
    private String optionA; private String optionB; private String optionC; private String optionD;
    private String correctAnswer;
}