package com.example.rag.extractor;

import java.io.InputStream;

import org.commonmark.node.Node;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.text.TextContentRenderer;

public class MarkdownFileExtractor implements FileExtractor {

	@Override
	public boolean supports(String filename) {
		return filename.toLowerCase().endsWith(".md");
	}

	@Override
	public String extractText(InputStream is) throws Exception {
		String md = new String(is.readAllBytes());
		Parser parser = Parser.builder().build();
		Node document = parser.parse(md);
		return TextContentRenderer.builder().build().render(document);
	}
}
