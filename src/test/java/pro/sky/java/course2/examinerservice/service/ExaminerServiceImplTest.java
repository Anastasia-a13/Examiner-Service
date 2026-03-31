package pro.sky.java.course2.examinerservice.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {

    @Mock
    private QuestionService questionService;

    @InjectMocks
    private ExaminerServiceImpl examinerService;

    @Test
    void testGetQuestions_AmountZero_ShouldReturnEmptySet() {
        when(questionService.getAll()).thenReturn(new HashSet<>());
        Collection<Question> result = examinerService.getQuestions(0);
        assertTrue(result.isEmpty());
    }

    @Test
    void getQuestions_EmptyQuestions_ShouldThrowException() {
        when(questionService.getAll()).thenReturn(new HashSet<>());
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> examinerService.getQuestions(1)
        );
        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        assertTrue(exception.getMessage().contains("Нет доступных вопросов"));
    }


    @Test
    void testGetQuestions_AmountGreaterThanAvailable_ShouldThrowException() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");
        Set<Question> mockQuestions = new HashSet<>(Arrays.asList(q1, q2));
        when(questionService.getAll()).thenReturn(mockQuestions);
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> examinerService.getQuestions(5)
        );
        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        assertTrue(exception.getMessage().contains("Запрошено 5 вопросов, доступно: 2"));
    }

    @Test
    void testGetAllQuestions_NormalCase() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");
        Question q3 = new Question("Q3", "A3");
        Set<Question> allQuestions = new HashSet<>(Arrays.asList(q1, q2, q3));
        when(questionService.getAll()).thenReturn(allQuestions);
        Collection<Question> result = examinerService.getQuestions(2);
        assertEquals(2, result.size());
        assertTrue(allQuestions.containsAll(result));
    }
}