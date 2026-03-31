package pro.sky.java.course2.examinerservice.service;

import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.Optional;
import java.util.Set;

public interface QuestionService {
    Question add(Question question);

    Question add(String question, String answer);

    Set<Question> getAll();

    boolean remove(Question question);

    Optional<Question> getRandomQuestion();
}