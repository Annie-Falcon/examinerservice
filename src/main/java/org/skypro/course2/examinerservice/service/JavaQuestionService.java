package org.skypro.course2.examinerservice.service;

import org.skypro.course2.examinerservice.exceptions.TryQuestionSearchException;
import org.skypro.course2.examinerservice.model.Question;
import org.skypro.course2.examinerservice.model.QuestionService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class JavaQuestionService implements QuestionService {
    private final Set<Question> questions;

    public JavaQuestionService() {
        this.questions = new HashSet<>();
        createQuestions();
    }

    public JavaQuestionService(Set<Question> questions) {
        this.questions = questions;
    }

    private void createQuestions() {
        add(new Question("В Java разрешено множественное наследование?", "Нет"));
        add(new Question("Что такое инициализация переменной?", "Присвоение какого-то значения переменной"));
        add(new Question("Что такое индекс в массиве?", "Номер ячейки массива"));
        add(new Question("Продолжите фразу. Итерация — это...", "очередной проход цикла"));
        add(new Question("Что такое переиспользование кода?", "Использование существующего метода в новом коде"));
        add(new Question("Можно ли изменять строку?", "Нет, нужно создать новую"));
        add(new Question("Какое нужно использовать слово, чтобы реализовать интерфейс?", "implements"));
        add(new Question("Как происходит нумерация индексов в массиве?", "С нуля"));
        add(new Question("Какой из символ обозначает операцию «И»?", "&&"));
        add(new Question("Какие методы могут использоваться в интерфейсе?", "Дефолтные, Статические, Абстрактные"));
    }

    public Question add(String questionText, String answerText) {
        Question newQuestion = new Question(questionText, answerText);
        questions.add(newQuestion);
        return newQuestion;
    }

    public Question add(Question newQuestion) {
        questions.add(newQuestion);
        return newQuestion;
    }

    public Question remove(String questionText, String answerText) {
        Question delQuestion = new Question(questionText, answerText);
        if (questions.contains(delQuestion)) {
            questions.removeIf(n -> Objects.equals(n.toString(), questionText + ": " + answerText));
        } else {
            throw new TryQuestionSearchException("Cоответствующий вопрос не найден!");
        }
        return delQuestion;
    }

    public Question getRandomQuestion() {
        if (!questions.isEmpty()) {
            int numRandom = ThreadLocalRandom.current().nextInt(questions.size());
            List<Question> questionList = new ArrayList<>(questions);
            return questionList.get(numRandom);
        } else {
            throw new TryQuestionSearchException("Список вопросов пуст!");
        }
    }

    public Collection<Question> getAll() {
        return questions;
    }

}
