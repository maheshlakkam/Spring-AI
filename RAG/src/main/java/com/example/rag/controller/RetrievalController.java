package com.example.rag.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.rag.service.KnowledgeQueryService;

@RestController
@RequestMapping("/rag/retrieve")
public class RetrievalController {

	private final KnowledgeQueryService queryService;

	public RetrievalController(KnowledgeQueryService queryService) {
		this.queryService = queryService;
	}

	@GetMapping("/ask")
	public String ask(@RequestParam("q") String query) {
		return queryService.answerQuery(query);
	}

	@GetMapping("/ask/details")
	public String askDetails(@RequestParam("q") String query) {
		return queryService.answerQueryWithAdvisor(query);
	}
}
