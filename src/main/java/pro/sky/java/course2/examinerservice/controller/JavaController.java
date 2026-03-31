package pro.sky.java.course2.examinerservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pro.sky.java.course2.examinerservice.domain.Question;
import pro.sky.java.course2.examinerservice.service.QuestionService;

import java.util.Collection;

@RestController
public class JavaController {
    private final QuestionService questionService;

    @Autowired
    public JavaController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping("/exam/java/add")
    public Question addQuestion(
            @RequestParam String question,
            @RequestParam String answer
    ) {
        Question newQuestion = new Question(question, answer);
        questionService.add(newQuestion);
        return newQuestion;
    }

    @DeleteMapping("/exam/java/remove")
    public boolean removeQuestion(
            @RequestParam String question,
            @RequestParam String answer
    ) {
        return questionService.remove(new Question(question, answer));
    }

    @GetMapping("/exam/java")
    public Collection<Question> getAllQuestions() {
        return questionService.getAll();
    }
}
