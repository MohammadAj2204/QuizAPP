package com.example.quizapp.Service;

import com.example.quizapp.Repository.QuestionRepository;
import com.example.quizapp.Repository.Round1QuestionRepository;
import com.example.quizapp.Repository.Round2QuestionRepository;
import com.example.quizapp.Repository.Round3QuestionRepository;
import com.example.quizapp.entity.Question;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;



@Service
public class QuestionService {

    private final Round1QuestionRepository round1Repository;
    private final Round2QuestionRepository round2Repository;
    private final Round3QuestionRepository round3Repository;

    public QuestionService(
            Round1QuestionRepository round1Repository,
            Round2QuestionRepository round2Repository,
            Round3QuestionRepository round3Repository) {

        this.round1Repository = round1Repository;
        this.round2Repository = round2Repository;
        this.round3Repository = round3Repository;
    }

    public List<Question> getQuestionsByRound(Integer roundNumber) {

        List<Question> questions = new ArrayList<>();

        switch (roundNumber) {

            case 1:
                round1Repository.findAll().forEach(q -> {
                    Question question = new Question();
                    question.setId(q.getId());
                    question.setQuestionText(q.getQuestionText());
                    question.setOptionA(q.getOptionA());
                    question.setOptionB(q.getOptionB());
                    question.setOptionC(q.getOptionC());
                    question.setOptionD(q.getOptionD());
                    question.setCorrectAnswer(q.getCorrectAnswer());
                    question.setRoundNumber(q.getRoundNumber());

                    questions.add(question);
                });
                break;

            case 2:
                round2Repository.findAll().forEach(q -> {
                    Question question = new Question();
                    question.setId(q.getId());
                    question.setQuestionText(q.getQuestionText());
                    question.setOptionA(q.getOptionA());
                    question.setOptionB(q.getOptionB());
                    question.setOptionC(q.getOptionC());
                    question.setOptionD(q.getOptionD());
                    question.setCorrectAnswer(q.getCorrectAnswer());
                    question.setRoundNumber(q.getRoundNumber());

                    questions.add(question);
                });
                break;

            case 3:
                round3Repository.findAll().forEach(q -> {
                    Question question = new Question();
                    question.setId(q.getId());
                    question.setQuestionText(q.getQuestionText());
                    question.setOptionA(q.getOptionA());
                    question.setOptionB(q.getOptionB());
                    question.setOptionC(q.getOptionC());
                    question.setOptionD(q.getOptionD());
                    question.setCorrectAnswer(q.getCorrectAnswer());
                    question.setRoundNumber(q.getRoundNumber());

                    questions.add(question);
                });
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid round number: " + roundNumber);
        }

        return questions;
    }
}


