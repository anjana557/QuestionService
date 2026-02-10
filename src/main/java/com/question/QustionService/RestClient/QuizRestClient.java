package com.question.QustionService.RestClient;

import com.question.QustionService.DTO.QuizDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class QuizRestClient {
    private final RestClient restClient;

    public QuizDto getQuizById(Long quizId){
        return restClient.get()
                .uri("/quiz/{id}",quizId)
                .retrieve()
                .body(QuizDto.class);
    }
}
