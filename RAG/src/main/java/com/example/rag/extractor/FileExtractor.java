package com.example.rag.extractor;

import java.io.InputStream;

public interface FileExtractor {
	
	boolean supports(String filename);

	String extractText(InputStream is) throws Exception;
}
