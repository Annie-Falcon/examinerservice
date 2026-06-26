package org.skypro.course2.examinerservice.model;

import java.util.Objects;

public class Question {
    private final String questionText;

    private final String answerText;

    public Question(String questionText, String answerText) {
        this.questionText = questionText;
        this.answerText = answerText;
    }

    public String getQuestion() {
        return questionText;
    }

    public String getAnswer() {
        return answerText;
    }

    @Override
    public String toString() {
        return getQuestion() + ": " + getAnswer();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Question question)) return false;
        return Objects.equals(questionText + answerText, question.questionText + question.answerText);
    }

    @Override
    public int hashCode() {
        return Objects.hash(questionText, answerText);
    }

}
