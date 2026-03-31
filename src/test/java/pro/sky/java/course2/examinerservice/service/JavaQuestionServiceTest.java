package pro.sky.java.course2.examinerservice.service;

import org.junit.jupiter.api.Test;
import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.Collection;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class JavaQuestionServiceTest {
    private final JavaQuestionService service = new JavaQuestionService();

    @Test
    void add_StringParameters_ShouldAddQuestionAndReturnIt() {
        String questionText = "What is Java?";
        String answerText = "Programming language";
        Question result = service.add(questionText, answerText);
        assertNotNull(result);
        assertEquals(questionText, result.getQuestion());
        assertEquals(answerText, result.getAnswer());
        Collection<Question> allQuestions = service.getAll();
        assertTrue(allQuestions.contains(result));
    }

    @Test
    void add_DuplicateStringParameters_ShouldNotAddDuplicate() {
        String questionText = "Duplicate question";
        String answerText = "Duplicate answer";
        Question firstAdd = service.add(questionText, answerText);
        Question secondAdd = service.add(questionText, answerText);
        assertEquals(firstAdd, secondAdd);
        Set<Question> allQuestions = service.getAll();
        assertEquals(1, allQuestions.size());
    }

    @Test
    void add_QuestionObject_ShouldAddAndReturnQuestion() {
        Question question = new Question("Test question", "Test answer");
        Question result = service.add(question);
        assertNotNull(result);
        assertEquals(question, result);
        Set<Question> allQuestions = service.getAll();
        assertTrue(allQuestions.contains(question));
    }

    @Test
    void getAll_EmptyService_ShouldReturnEmptySet() {
        Set<Question> result = service.getAll();
        assertNotNull(result);
        assertTrue(result.isEmpty());
        assertEquals(0, result.size());
    }

    @Test
    void getAll_AfterAddingQuestions_ShouldReturnAllQuestions() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");
        service.add(q1);
        service.add(q2);
        Set<Question> result = service.getAll();
        assertEquals(2, result.size());
        assertTrue(result.contains(q1));
        assertTrue(result.contains(q2));
    }

    @Test
    void remove_ExistingQuestion_ShouldRemoveAndReturnTrue() {
        Question questionToRemove = new Question("To remove", "Answer");
        service.add(questionToRemove);
        boolean result = service.remove(questionToRemove);
        assertTrue(result);
        Set<Question> remainingQuestions = service.getAll();
        assertFalse(remainingQuestions.contains(questionToRemove));
    }

    @Test
    void remove_NonExistingQuestion_ShouldReturnFalse() {
        Question nonExisting = new Question("Non existing", "Answer");
        boolean result = service.remove(nonExisting);
        assertFalse(result);
    }

    @Test
    void getRandomQuestion_EmptyService_ShouldReturnEmptyOptional() {
        Optional<Question> result = service.getRandomQuestion();
        assertFalse(result.isPresent());
    }

    @Test
    void getRandomQuestion_SingleQuestion_ShouldReturnThatQuestion() {
        Question singleQuestion = new Question("Single", "Answer");
        service.add(singleQuestion);
        Optional<Question> result = service.getRandomQuestion();
        assertTrue(result.isPresent());
        assertEquals(singleQuestion, result.get());
    }

    @Test
    void getRandomQuestion_MultipleQuestions_ShouldReturnOneOfThem() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");
        Question q3 = new Question("Q3", "A3");
        service.add(q1);
        service.add(q2);
        service.add(q3);
        Optional<Question> result = service.getRandomQuestion();
        assertTrue(result.isPresent());
        Question returnedQuestion = result.get();
        assertTrue(returnedQuestion.equals(q1) ||
                returnedQuestion.equals(q2) ||
                returnedQuestion.equals(q3));
    }
}