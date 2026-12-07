
package com.quiz.onlinequizplatform.repository;

import com.quiz.onlinequizplatform.model.QuizResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizResultRepository
        extends JpaRepository<QuizResult, Long> {

}
