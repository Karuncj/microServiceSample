package com.question.QuestionService.ServiceImpl;

import com.question.QuestionService.Entity.QuestionEntity;
import com.question.QuestionService.Repository.QuestionRepository;
import com.question.QuestionService.Service.QuestionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;

    public QuestionServiceImpl(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    @Override
    public QuestionEntity add(QuestionEntity question) {
        return questionRepository.save(question);
    }

    @Override
    public List<QuestionEntity> get() {
        return questionRepository.findAll();
    }

    @Override
    public QuestionEntity get(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));
    }

    @Override
    public QuestionEntity update(Long id, QuestionEntity question) {
        QuestionEntity existing = get(id);
        existing.setQuestionText(question.getQuestionText());
        return questionRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        questionRepository.deleteById(id);
    }

    @Override
    public List<QuestionEntity> getQuestionsByQuizId(Long quizId) {
        return questionRepository.findByQuizId(quizId);
    }
}

