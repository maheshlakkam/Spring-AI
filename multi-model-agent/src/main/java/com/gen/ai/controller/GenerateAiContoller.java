package com.gen.ai.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gen.ai.service.GenerateAiService;

import reactor.core.Disposable;

@RestController
public class GenerateAiContoller {

	@Autowired
	GenerateAiService generateAiService;

	@GetMapping("/ai/chat")
	public Disposable chat(@RequestParam String query, @RequestParam(defaultValue = "ollama") String provider) {
		return generateAiService.chat(query, provider);
	}

}
