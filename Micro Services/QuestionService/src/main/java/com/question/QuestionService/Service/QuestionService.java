package com.question.QuestionService.Service;

import com.question.QuestionService.Entity.QuestionEntity;

import java.util.List;

public interface QuestionService {
    QuestionEntity add(QuestionEntity question);
    List<QuestionEntity> get();
    QuestionEntity get(Long id);
    QuestionEntity update(Long id, QuestionEntity question);
    void delete(Long id);
    List<QuestionEntity> getQuestionsByQuizId(Long quizId);
}

