package com.ollama.advisor.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.ollama.advisor.guard.SafeGuardAdvisor;
import com.ollama.advisor.guard.TokenPrintAdvisor;

@Configuration 
public class OllamaConfig {

	    @Bean
	    public ChatClient chatClient(ChatClient.Builder builder) {
	        return builder
	        		.defaultAdvisors(new TokenPrintAdvisor(),new SimpleLoggerAdvisor(), new SafeGuardAdvisor())
	                .defaultSystem("You are a helpful coding assistant.")
	                .defaultOptions(
	                        OllamaChatOptions.builder()
	                                .model("llama3.2:3b")
	                                .temperature(0.3)
	                                .maxTokens(500)
	                                .build()
	                )
	                .build();
	    }
	}