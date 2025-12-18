package com.jmdecerio.spring_ai_tools.config;

import com.jmdecerio.spring_ai_tools.tools.TimeTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class ConfigAI {

    @Bean
    public ChatClient getChatCLient(ChatClient.Builder chatClientBuilder,
                         TimeTools timeTools) {
        return chatClientBuilder
                //.defaultTools(timeTools)
                .build();
    }

}
