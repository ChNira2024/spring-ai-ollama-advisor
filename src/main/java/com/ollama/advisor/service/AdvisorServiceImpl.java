package com.ollama.advisor.service;

import java.nio.charset.StandardCharsets;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;

@Service
public class AdvisorServiceImpl implements IAdvisorService{

    private final ChatClient chatClient;

    public AdvisorServiceImpl(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    //Use @Value to inject file
    @Value("classpath:prompts/system-message.st")
    private Resource systemMessageResource;
    
    @Value("classpath:prompts/user-message.st")
    private Resource userMessage;

	@Override
	public String chatTemplate(String query) {
	    String systemText = loadFile(systemMessageResource);
		return this.chatClient.prompt().system(system ->system.text(systemText))
				                       .user(user ->user.text(this.userMessage)
				                       .param("concept",query))
		                              .call()
		                              .content();
	}
	private String loadFile(Resource resource) {
	    try {
	        return new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
	    } catch (Exception e) {
	        throw new RuntimeException(e);
	    }
	}
//-------------------------------------------------
    @Override
    public String askAI(String question) {

        ChatResponse response = chatClient.prompt(question).call().chatResponse();

        String output = response.getResult().getOutput().getText();

        return output;
    }
//-------------------------------------------------------------   
	@Override
	public Flux<String> getPromptResponseAsStream(String query) {
		String systemText = loadFile(systemMessageResource);
		return this.chatClient.prompt().system(system ->system.text(systemText))
				                       .user(user ->user.text(this.userMessage)
				                       .param("concept",query))
		                              .stream()
		                              .content();
	
	}

}