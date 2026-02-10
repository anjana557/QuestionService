package com.question.QustionService.service;

import com.question.QustionService.entity.Question;

import java.util.List;

public interface QuestionService {
    Question create(Question question);
    List<Question> get();
    Question getOne(Long questionId);
    Question put( Long id, Question question);
    void delete(Long id);

    List<Question> getByQuizId(Long QuizId);
}
