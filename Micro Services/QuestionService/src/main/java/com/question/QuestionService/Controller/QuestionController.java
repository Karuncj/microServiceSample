package com.question.QuestionService.Controller;

import com.question.QuestionService.Entity.QuestionEntity;
import com.question.QuestionService.Service.QuestionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("/")
    public String home() {
        return "QuestionService is running";
    }

    @PostMapping("/add")
    public ResponseEntity<QuestionEntity> addQuestion(@RequestBody QuestionEntity question) {
        return new ResponseEntity<>(questionService.add(question), HttpStatus.CREATED);
    }

    @GetMapping("/get")
    public ResponseEntity<List<QuestionEntity>> getAllQuestions() {
        return ResponseEntity.ok(questionService.get());
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionEntity> getQuestionById(@PathVariable Long id) {
        return ResponseEntity.ok(questionService.get(id));
    }

    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<List<QuestionEntity>> getQuestionsByQuizId(@PathVariable Long quizId) {
        return ResponseEntity.ok(questionService.getQuestionsByQuizId(quizId));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {
        questionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

