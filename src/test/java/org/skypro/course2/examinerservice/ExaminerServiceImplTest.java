package org.skypro.course2.examinerservice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.course2.examinerservice.exceptions.TryGetQuestionException;
import org.skypro.course2.examinerservice.service.ExaminerServiceImpl;
import org.skypro.course2.examinerservice.service.JavaQuestionService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class ExaminerServiceImplTest {
    @Mock
    private JavaQuestionService javaQuestionServiceTest;

    @InjectMocks
    private ExaminerServiceImpl examinerServiceImplTest;

    @BeforeEach
    void setUp() {
        javaQuestionServiceTest = new JavaQuestionService();
        examinerServiceImplTest = new ExaminerServiceImpl(javaQuestionServiceTest);
    }

    @Test
    void whenGetQuestions_rightNumber() {
        //Mockito.when(questionServiceTest.getAll()).thenReturn(javaQuestionServiceTest.getAll());
        assertEquals(5, examinerServiceImplTest.getQuestions(5).size());
    }

    @Test
    void whenGetQuestions_bigNumber() {
        assertThrows(TryGetQuestionException.class, () -> examinerServiceImplTest.getQuestions(15));
    }

    @Test
    void whenGetQuestions_wrongNumber() {
        assertThrows(TryGetQuestionException.class, () -> examinerServiceImplTest.getQuestions(0));
    }

}
