
package com.quiz.onlinequizplatform.service;

import com.quiz.onlinequizplatform.model.QuizResult;
import com.quiz.onlinequizplatform.repository.QuizResultRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizResultService {

    private final QuizResultRepository quizResultRepository;

    public QuizResultService(QuizResultRepository quizResultRepository) {
        this.quizResultRepository = quizResultRepository;
    }

    public QuizResult saveResult(QuizResult result) {
        return quizResultRepository.save(result);
    }

    public List<QuizResult> getAllResults() {
        return quizResultRepository.findAll();
    }

    public QuizResult getResultById(Long id) {
        return quizResultRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Quiz result not found"));
    }

    public void deleteResult(Long id) {
        quizResultRepository.deleteById(id);
    }
}
