package com.example.rag.service;

import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.stereotype.Service;

@Service
public class KnowledgeDataInjector {

	private final PgVectorStore pgVectorStore;

	public KnowledgeDataInjector(PgVectorStore pgVectorStore) {
		this.pgVectorStore = pgVectorStore;
	}

	public void injectText(List<String> texts) {
		List<Document> docs = texts.stream().map(text -> new Document(text)).toList();
		pgVectorStore.add(docs);
	}
}
