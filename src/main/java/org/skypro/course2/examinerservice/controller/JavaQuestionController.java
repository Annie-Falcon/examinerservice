package org.skypro.course2.examinerservice.controller;

import org.skypro.course2.examinerservice.exceptions.TryQuestionSearchException;
import org.skypro.course2.examinerservice.model.QuestionService;
import org.skypro.course2.examinerservice.model.Question;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {
    private final QuestionService questionService;

    public JavaQuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @ExceptionHandler(TryQuestionSearchException.class)
    public ResponseEntity<String> tryQuestionRemoveExceptionHandler
            (TryQuestionSearchException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    //http://localhost:8080/exam/java
    @GetMapping()
    public Collection<Question> getQuestions() {
        return questionService.getAll();
    }

    //http://localhost:8080/exam/java/get
    @GetMapping("/get")
    public Question getQuestion() {
        return questionService.getRandomQuestion();
    }

    // http://localhost:8080/exam/java/add?question=QuestionText&answer=QuestionAnswer
    // http://localhost:8080/exam/java/add?question=Можно ли создать собственный метод?&answer=да
    // http://localhost:8080/exam/java/add?question=Как можно сравнивать объекты?&answer=С помощью метода equals
    // http://localhost:8080/exam/java/add?question=Что такое эксепшены?&answer=Ошибки в Java
    @GetMapping("/add")
    public Question addQuestion(@RequestParam("question") String questionText
            , @RequestParam("answer") String answerText) {
        return questionService.add(questionText, answerText);
    }

    // http://localhost:8080/exam/java/remove?question=QuestionText&answer=QuestionAnswer
    // http://localhost:8080/exam/java/remove?question=Что такое эксепшены?&answer=Ошибки в Java
    @GetMapping("/remove")
    public Question removeQuestion(@RequestParam("question") String questionText
            , @RequestParam("answer") String answerText) {
        return questionService.remove(questionText, answerText);
    }

}
