package org.skypro.course2.examinerservice.exceptions;

public class TryGetQuestionException extends RuntimeException {
    public TryGetQuestionException() {
        super("Указано недопустимое количество вопросов!");
    }

}

