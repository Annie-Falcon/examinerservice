package org.skypro.course2.examinerservice.model;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.Collection;

@Component
@SessionScope
public interface QuestionService {
    Question add(String questionText, String answerText);

    Question remove(String questionText, String answerText);

    Question getRandomQuestion();

    Collection<Question> getAll();

}
