package org.skypro.course2.examinerservice.service;

import org.skypro.course2.examinerservice.model.Question;
import org.springframework.stereotype.Component;

import java.util.Collection;

@Component
public interface ExaminerService {
    Collection<Question> getQuestions(int amount);

}
