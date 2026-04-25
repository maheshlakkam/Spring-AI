package com.example.rag.extractor;

import java.io.InputStream;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;

public class WordFileExtractor implements FileExtractor {

	@Override
	public boolean supports(String filename) {
		return filename.toLowerCase().endsWith(".docx");
	}

	@Override
	public String extractText(InputStream is) throws Exception {
		try (XWPFDocument doc = new XWPFDocument(is)) {
			StringBuilder sb = new StringBuilder();
			for (XWPFParagraph p : doc.getParagraphs()) {
				sb.append(p.getText()).append("\n");
			}
			return sb.toString();
		}
	}
}
