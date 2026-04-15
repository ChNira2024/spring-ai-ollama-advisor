package com.ollama.advisor.service;

import reactor.core.publisher.Flux;

public interface IAdvisorService {

	String chatTemplate(String query);
	public String askAI(String question);
	
	Flux<String> getPromptResponseAsStream(String query);

}
