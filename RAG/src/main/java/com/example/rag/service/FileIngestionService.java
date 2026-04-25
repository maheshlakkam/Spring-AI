package com.example.rag.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.rag.extractor.FileExtractor;
import com.example.rag.extractor.FileExtractorFactory;
import com.example.rag.utility.FileUtilites;

@Service
public class FileIngestionService {

	private final PgVectorStore pgVectorStore;
	private final FileExtractorFactory extractorFactory;

	public FileIngestionService(PgVectorStore pgVectorStore, FileExtractorFactory extractorFactory) {
		this.pgVectorStore = pgVectorStore;
		this.extractorFactory = extractorFactory;
	}

	public void ingestFile(MultipartFile file) throws Exception {
		String filename = file.getOriginalFilename();
		if (filename == null)
			throw new IllegalArgumentException("File must have a name");

		FileExtractor extractor = extractorFactory.getExtractor(filename);
		String text = extractor.extractText(file.getInputStream());

		List<String> chunks = FileUtilites.chunkText(text, 800);
		List<Document> docs = new ArrayList<>();

		for (int i = 0; i < chunks.size(); i++) {
			docs.add(new Document(UUID.randomUUID().toString(), chunks.get(i), Map.of("", "")));
		}

		pgVectorStore.add(docs);
	}

}
