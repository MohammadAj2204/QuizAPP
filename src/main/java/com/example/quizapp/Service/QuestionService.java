package com.example.quizapp.Service;

import com.example.quizapp.Repository.QuestionRepository;
import com.example.quizapp.entity.Question;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {


    private final QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public List<Question> getQuestionsByRound(Integer roundNumber) {
        return questionRepository.findByRoundNumber(roundNumber);


    }
}
