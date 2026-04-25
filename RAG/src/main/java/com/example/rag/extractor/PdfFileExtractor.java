package com.example.rag.extractor;

import java.io.InputStream;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

public class PdfFileExtractor implements FileExtractor {

	@Override
	public boolean supports(String filename) {
		return filename.toLowerCase().endsWith(".pdf");
	}

	@Override
	public String extractText(InputStream is) throws Exception {
		try (PDDocument pdfDoc = Loader.loadPDF(new RandomAccessReadBuffer(is))) {
			PDFTextStripper stripper = new PDFTextStripper();
			return stripper.getText(pdfDoc);
		}
	}

}
