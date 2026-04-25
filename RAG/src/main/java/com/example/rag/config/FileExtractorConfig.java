package com.example.rag.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.rag.extractor.FileExtractor;
import com.example.rag.extractor.FileExtractorFactory;
import com.example.rag.extractor.MarkdownFileExtractor;
import com.example.rag.extractor.PdfFileExtractor;
import com.example.rag.extractor.WordFileExtractor;

@Configuration
public class FileExtractorConfig {

	@Bean
	public PdfFileExtractor pdfFileExtractor() {
		return new PdfFileExtractor();
	}

	@Bean
	public WordFileExtractor wordFileExtractor() {
		return new WordFileExtractor();
	}

	@Bean
	public MarkdownFileExtractor markdownFileExtractor() {
		return new MarkdownFileExtractor();
	}

	@Bean
	public FileExtractorFactory fileExtractorFactory(List<FileExtractor> extractors) {
		return new FileExtractorFactory(extractors);
	}
}
