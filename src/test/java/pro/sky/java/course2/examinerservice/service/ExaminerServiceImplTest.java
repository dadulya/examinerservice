package pro.sky.java.course2.examinerservice.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.web.server.ResponseStatusException;
import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ExaminerServiceImplTest {

    private QuestionService questionService;
    private ExaminerServiceImpl examinerService;

    @BeforeEach
    void setUp() {

        questionService = Mockito.mock(QuestionService.class);

        examinerService = new ExaminerServiceImpl(questionService);
    }

    @Test
    void getQuestionsTest() {

        when(questionService.getAll()).thenReturn(List.of(
                new Question("Q1","A1"),
                new Question("Q2","A2"),
                new Question("Q3","A3")
        ));

        when(questionService.getRandomQuestion())
                .thenReturn(new Question("Q1","A1"))
                .thenReturn(new Question("Q2","A2"));

        var result = examinerService.getQuestions(2);

        assertEquals(2, result.size());
    }

    @Test
    void amountMoreThanSizeTest() {

        when(questionService.getAll()).thenReturn(List.of());

        assertThrows(ResponseStatusException.class,
                () -> examinerService.getQuestions(5));
    }

    @Test
    void amountZeroTest() {

        when(questionService.getAll()).thenReturn(List.of());

        var result = examinerService.getQuestions(0);

        assertEquals(0, result.size());
    }
}