
package com.example.quizplatform.controller;

import com.example.quizplatform.model.Question;
import com.example.quizplatform.service.QuestionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final QuestionService questionService;

    public AdminController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("/questions")
    public String showQuestions(Model model) {
        model.addAttribute(
                "questions",
                questionService.getAllQuestions()
        );

        return "admin-questions";
    }

    @PostMapping("/questions/add")
    public String addQuestion(@ModelAttribute Question question) {
        questionService.addQuestion(question);
        return "redirect:/admin/questions";
    }

    @GetMapping("/questions/delete/{id}")
    public String deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return "redirect:/admin/questions";
    }
}
