package com.example.quizapp.Controller;
import org.springframework.ui.Model;

import com.example.quizapp.Service.QuestionService;
import com.example.quizapp.entity.Question;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class QuizController {

    private final QuestionService questionService;
    public QuizController(QuestionService questionService){
        this.questionService=questionService;
    }
    @GetMapping("/")
    public String home() {
        return "index";
    }
    @GetMapping("/round/{roundNumber}")
    public String showround(@PathVariable Integer roundNumber, Model model ){
        if (roundNumber < 1 || roundNumber > 3) {
            return "redirect:/";
        }
        List<Question> questions = questionService.getQuestionsByRound(roundNumber);

        model.addAttribute ("questions", questions);
        model.addAttribute ("roundNumber", roundNumber);

        return "quiz";
    }




}
