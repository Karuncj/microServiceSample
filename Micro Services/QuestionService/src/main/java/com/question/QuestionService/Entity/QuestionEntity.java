package com.question.QuestionService.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class QuestionEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long QuestionId;
        private String questionText;
        private Long quizId;
}
