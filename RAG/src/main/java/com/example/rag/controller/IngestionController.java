package com.example.rag.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.rag.service.IngestionService;

@RestController
@RequestMapping("/rag/ingest")
public class IngestionController {

	private final IngestionService ingestionService;

	public IngestionController(IngestionService ingestionService) {
		this.ingestionService = ingestionService;
	}

	@PostMapping("/text")
	public String injectText(@RequestBody List<String> texts) {
		ingestionService.injectText(texts);
		return "Text docs injected into vector DB!";
	}

	@PostMapping("/pdf")
	public String ingestFile(@RequestParam("file") MultipartFile file) throws Exception {
		ingestionService.ingestFile(file);
		return "File ingested into vector DB!";
	}

}
