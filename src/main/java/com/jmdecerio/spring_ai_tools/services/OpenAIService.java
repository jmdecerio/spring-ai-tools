package com.jmdecerio.spring_ai_tools.services;


import com.jmdecerio.spring_ai_tools.model.Answer;
import com.jmdecerio.spring_ai_tools.model.Question;

/**
 * Created by jt, Spring Framework Guru.
 */
public interface OpenAIService {

    Answer getAnswer(Question question);
}
