package com.example.rag.extractor;

import java.util.List;

public class FileExtractorFactory {

	private final List<FileExtractor> extractors;

	public FileExtractorFactory(List<FileExtractor> extractors) {
		this.extractors = extractors;
	}

	public FileExtractor getExtractor(String filename) {
		return extractors.stream().filter(e -> e.supports(filename)).findFirst()
				.orElseThrow(() -> new IllegalArgumentException("Unsupported file type: " + filename));
	}
}
