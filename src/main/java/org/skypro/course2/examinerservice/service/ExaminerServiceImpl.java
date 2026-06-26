package org.skypro.course2.examinerservice.service;

import org.skypro.course2.examinerservice.exceptions.TryGetQuestionException;
import org.skypro.course2.examinerservice.model.Question;
import org.skypro.course2.examinerservice.model.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    Random random = new Random();
    private final QuestionService questionService;

    @Autowired
    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    public Collection<Question> getQuestions(int amount) {
        ArrayList<Question> searchList = new ArrayList<>(questionService.getAll());
        Collection<Question> result = new ArrayList<>();

        if ((amount > questionService.getAll().size()) || (amount <= 0)) {
            throw new TryGetQuestionException();
        } else {
            for (int i = 0; i < amount; i++) {
                int randomIndex = random.nextInt(searchList.size());
                Question element = searchList.get(randomIndex);
                result.add(element);
                searchList.remove(randomIndex); // Удаление выбранного элемента
            }
        }
        return result;
    }
}
