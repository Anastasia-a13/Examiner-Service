package pro.sky.java.course2.examinerservice.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        Set<Question> allQuestions = questionService.getAll();
        if (amount <= 0) {
            return new HashSet<>();
        }
        if (allQuestions.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Нет доступных вопросов");
        }
        if (amount > allQuestions.size()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Запрошено " + amount + " вопросов, доступно: " + allQuestions.size()
            );
        }
        List<Question> questionsList = new ArrayList<>(allQuestions);
        Collections.shuffle(questionsList);
        return new HashSet<>(questionsList.subList(0, amount));
    }
}