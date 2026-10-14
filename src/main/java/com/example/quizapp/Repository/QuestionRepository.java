package com.example.quizapp.Repository;

import com.example.quizapp.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository <Question,Long> {


        List<Question> findByRoundNumber(Integer roundNumber);
}
