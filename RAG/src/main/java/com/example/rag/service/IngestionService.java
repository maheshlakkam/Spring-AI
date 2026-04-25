package com.example.rag.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Service
public class IngestionService {
	private final KnowledgeDataInjector knowledgeDataInjector;
	private final FileIngestionService fileIngestionService;

	public IngestionService(KnowledgeDataInjector knowledgeDataInjector, FileIngestionService fileIngestionService) {
		this.knowledgeDataInjector = knowledgeDataInjector;
		this.fileIngestionService = fileIngestionService;
	}

	public String injectText(@RequestBody List<String> texts) {
		knowledgeDataInjector.injectText(texts);
		return "Text docs injected into vector DB!";
	}

	public String ingestFile(@RequestParam("file") MultipartFile file) throws Exception {
		fileIngestionService.ingestFile(file);
		return "File ingested into vector DB!";
	}
}
