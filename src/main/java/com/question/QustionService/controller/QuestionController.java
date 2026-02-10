package com.question.QustionService.controller;

import com.question.QustionService.entity.Question;
import com.question.QustionService.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
@RequiredArgsConstructor
public class QuestionController {
    private final QuestionService questionService;

    // use logging
    private Logger logger = LoggerFactory.getLogger(QuestionController.class);

    @PostMapping
    public Question create(@RequestBody Question question){
        logger.info("This is question created.");
        return questionService.create(question);
    }
    @GetMapping
    public List<Question> get(){
        logger.info("Get All questions.");
        return questionService.get();
    }

    @GetMapping("/{questionId}")
    public Question getOne(@PathVariable Long questionId){
        return questionService.getOne(questionId);
    }

    @PutMapping("/{id}")
    public Question put(@PathVariable Long id, @RequestBody Question question){
        return questionService.put(id, question);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        questionService.delete(id);
    }

    @GetMapping("/quiz/{quizId}")
    public List<Question> getQuestionByQuizId(@PathVariable Long quizId){
        return questionService.getByQuizId(quizId);
    }
}
