package org.skypro.course2.examinerservice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.course2.examinerservice.exceptions.TryQuestionSearchException;
import org.skypro.course2.examinerservice.model.Question;
import org.skypro.course2.examinerservice.service.JavaQuestionService;

import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
public class JavaQuestionServiceTest {
    private final Set<Question> questionsTest = new HashSet<>();

    private JavaQuestionService javaQuestionOneServiceTest;
    private JavaQuestionService javaQuestionServiceTest;

    private final String questionTest = "Question test";
    private final String answerTest = "Answer test";
    private final Question newQuestionTest = new Question(questionTest, answerTest);

    @BeforeEach
    void setUp() {
        javaQuestionServiceTest = new JavaQuestionService();

        javaQuestionOneServiceTest = new JavaQuestionService(questionsTest);
    }

    @Test
    void whenJavaQuestion_fill_getAll() {
        assertEquals(10, javaQuestionServiceTest.getAll().size());
    }

    @Test
    void whenJavaQuestion_empty_getAll() {
        assertThat(javaQuestionOneServiceTest.getAll().isEmpty());
    }

    @Test
    void whenJavaQuestion_add_string() {
        Question result = javaQuestionOneServiceTest.add(questionTest, answerTest);
        assertEquals(questionTest + ": " + answerTest, result.toString());
        assertEquals(javaQuestionOneServiceTest.getAll().size(), 1);
        assertEquals(questionsTest.size(), 1);
    }

    @Test
    void whenJavaQuestion_add_question() {
        Question result = javaQuestionOneServiceTest.add(newQuestionTest);
        assertEquals(newQuestionTest, result);
        assertEquals(javaQuestionOneServiceTest.getAll().size(), 1);
        assertEquals(questionsTest.size(), 1);
    }

    @Test
    void whenJavaQuestion_add_questionDoubleSame() {
        javaQuestionOneServiceTest.add(newQuestionTest);
        javaQuestionOneServiceTest.add(newQuestionTest);
        assertEquals(1, javaQuestionOneServiceTest.getAll().size());
    }

    @Test
    void whenJavaQuestion_add_stringDoubleSame() {
        javaQuestionOneServiceTest.add(questionTest, answerTest);
        javaQuestionOneServiceTest.add(questionTest, answerTest);
        assertEquals(1, javaQuestionOneServiceTest.getAll().size());
    }

    @Test
    void whenJavaQuestion_remove_existsQuestion() {
        Question result = javaQuestionServiceTest.remove("Можно ли изменять строку?", "Нет, нужно создать новую");
        assertEquals(9, javaQuestionServiceTest.getAll().size());
        assertEquals("Можно ли изменять строку?: Нет, нужно создать новую", result.toString());
    }

    @Test
    void whenJavaQuestion_remove_notExistsQuestion() {
        assertThrows(TryQuestionSearchException.class, () -> javaQuestionServiceTest.remove(questionTest, answerTest));
    }

    @Test
    void whenJavaQuestion_Empty_getRandom() {
        assertThrows(TryQuestionSearchException.class, () -> javaQuestionOneServiceTest.getRandomQuestion());
    }

    @Test
    void whenJavaQuestion_notEmpty_getRandom() {
        javaQuestionOneServiceTest.add(newQuestionTest);
        assertEquals(javaQuestionOneServiceTest.getRandomQuestion(), newQuestionTest);
    }

}
