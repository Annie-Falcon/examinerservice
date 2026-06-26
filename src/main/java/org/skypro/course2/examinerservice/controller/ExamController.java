package org.skypro.course2.examinerservice.controller;

import org.skypro.course2.examinerservice.exceptions.TryGetQuestionException;
import org.skypro.course2.examinerservice.model.Question;
import org.skypro.course2.examinerservice.service.ExaminerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
public class ExamController {
    private final ExaminerService examinerService;

    public ExamController(ExaminerService examinerService) {
        this.examinerService = examinerService;
    }

    @ExceptionHandler(TryGetQuestionException.class)
    public ResponseEntity<String> tryGetQuestionExceptionHandler
            (TryGetQuestionException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    // http://localhost:8080/exam/get/5
    @GetMapping("/exam/get/{amount}")
    public Collection<Question> getQuestions(@PathVariable("amount") int amount) {
        return examinerService.getQuestions(amount);
    }

}
