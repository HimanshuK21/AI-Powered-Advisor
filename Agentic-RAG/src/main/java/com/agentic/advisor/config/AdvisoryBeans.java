package com.agentic.advisor.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.model.chat.client.autoconfigure.ChatClientBuilderConfigurer;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class AdvisoryBeans {

	@Bean
	@Scope("prototype")
	public ChatClient.Builder openAiChatClientBuilder(
	        ChatClientBuilderConfigurer configurer, 
	        @Qualifier("googleGenAiChatModel") ChatModel chatModel) {
	    
	    return configurer.configure(ChatClient.builder(chatModel));
	}
}
