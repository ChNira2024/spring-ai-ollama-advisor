package com.ollama.advisor.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ollama.advisor.service.AdvisorServiceImpl;

import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/advisor")
public class AdvisorController {

    private final AdvisorServiceImpl aiService;

    public AdvisorController(AdvisorServiceImpl aiService) {
        this.aiService = aiService;
    }
    
    @GetMapping("/ask1")
    public String chatTemplate(@RequestParam(value="q") String q) {
        return aiService.chatTemplate(q);
    }
    
    @GetMapping("/ask2")
    public String ask(@RequestParam(value="q") String q) {
        return aiService.askAI(q);
    }
    
    //Streaming flow api
    @GetMapping("/stream-chat")
	public ResponseEntity<Flux<String>> getDataAsStreamFlow(@RequestParam(value="query")String query) {
		System.out.println("query"+query);
		Flux<String> response = aiService.getPromptResponseAsStream(query);
		return ResponseEntity.ok(response);
	
	}
}