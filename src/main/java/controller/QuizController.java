
package com.example.quizplatform.controller;

import com.example.quizplatform.service.QuestionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class QuizController {

    private final QuestionService questionService;

    public QuizController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("/quiz")
    public String showQuiz(Model model) {

        model.addAttribute(
                "questions",
                questionService.getAllQuestions()
        );

        return "quiz";
    }
}
