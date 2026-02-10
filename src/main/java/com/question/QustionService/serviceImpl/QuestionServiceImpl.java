package com.question.QustionService.serviceImpl;

import com.question.QustionService.DTO.QuizDto;
import com.question.QustionService.RestClient.QuizRestClient;
import com.question.QustionService.entity.Question;
import com.question.QustionService.repository.QuestionRepository;
import com.question.QustionService.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {
    private final QuestionRepository questionRepository;
    private Logger logger = LoggerFactory.getLogger(QuestionServiceImpl.class);

    // simple create question
//    @Override
//    public Question create(Question question) {
//        return questionRepository.save(question);
//    }


    // using restclient
    private final QuizRestClient quizRestClient;
    @Override
    public Question create(Question question) {
        final QuizDto quizById = quizRestClient.getQuizById(question.getQuizId());
        if (quizById == null){
            throw new RuntimeException("quiz not found with id "+ question.getQuizId());
        }
        return questionRepository.save(question);
    }

    @Override
    public List<Question> get() {
        return questionRepository.findAll();

    }

    @Override
    public Question getOne(Long questionId) {
        return questionRepository.findById(questionId).orElseThrow(()->new RuntimeException("Question not found ! !"));
    }

    @Override
    public Question put(Long id, Question question) {
        Question byId = questionRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Question not found ! ! "));
        byId.setQuestion(question.getQuestion());
        byId.setQuizId(question.getQuizId());
        return questionRepository.save(question);
    }
//    @Override
//    public Question put(Long id, Question question) {
//        Question byId = questionRepository.findById(id)
//                .orElseThrow(()-> new RuntimeException("Question not found ! ! "));
//        byId.setQuestion(question.getQuestion());
//        return questionRepository.save(question);
//    }

    @Override
    public void delete(Long id) {
        if (!questionRepository.existsById(id)){
            //throw new RuntimeException("question not found ! !");
            logger.error("Question not found ! !");
            logger.info("Question not found ! !");
            logger.warn("Question not found ! !");
            logger.debug("Question not found ! !");
            logger.trace("Question not found ! !");

        }
        questionRepository.deleteById(id);

    }

    @Override
    public List<Question> getByQuizId(Long quizId) {
        quizRestClient.getQuizById(quizId);
        return questionRepository.findByQuizId(quizId);
    }

}
