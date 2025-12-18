package com.jmdecerio.spring_ai_tools.services;


import com.jmdecerio.spring_ai_tools.model.Answer;
import com.jmdecerio.spring_ai_tools.model.Question;
import com.jmdecerio.spring_ai_tools.tools.TimeTools;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

/**
 * Created by jt, Spring Framework Guru.
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class OpenAIServiceImpl implements OpenAIService {

    private final ChatClient chatClient;
    private final TimeTools timeTools;

    @Override
    public Answer getAnswer(Question question) {
        return chatClient.prompt()
                .user(question.question())
                .tools(timeTools)
                .call()
                .entity(Answer.class);

    }
}


















