package com.example.rag.config;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmbeddingConfig {

	private final EmbeddingModel embeddingModel;

	public EmbeddingConfig(EmbeddingModel embeddingModel) {
		this.embeddingModel = embeddingModel;
	}

	@Bean
	public EmbeddingModel embeddingModel() {
		return embeddingModel;
	}
}
