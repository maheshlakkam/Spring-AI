package com.example.rag.service;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.document.Document;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.preretrieval.query.transformation.RewriteQueryTransformer;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class KnowledgeQueryService {

	@Autowired
	private ChatClient.Builder chatClientBuilder;

	@Autowired
	private PgVectorStore pgVectorStore;

	public String answerQuery(String query) {
		// 1. Retrieve: get similar document/text from vector DB
		List<Document> relevantDocs = pgVectorStore.similaritySearch(query);

		// 2. Augmentation: Build prompt using using response from vector DB as context
		// with user query
		StringBuilder contextBuilder = new StringBuilder();
		for (Document doc : relevantDocs) {
			contextBuilder.append("Source: ").append(doc.getId()).append("\n").append(doc.getText()).append("\n\n");
		}
		String prompt = "Use the following context to answer:\n" + contextBuilder + "\nUser query: " + query;

		// 3. Generation: call LLM for the answers
		ChatResponse response = chatClientBuilder.defaultAdvisors(new SimpleLoggerAdvisor()).build().prompt()
				.user(prompt).call().chatResponse();
		if (response != null)
			return response.getResult().getOutput().getText();
		else
			return "Unable to serve your request at this time!";
	}

	/*
	 * Advanced RAG with Query Transformers - it allows us to explicitly plug in
	 * query transformers, document retrievers, and augmenter. These transformers
	 * use an LLM to refine or expand the user's initial question before it is sent
	 * to the vector store
	 */
	public String answerQueryWithAdvisor(String query) {
		// Query Transformers use an LLM to refine or expand the user's initial question
		// before it is sent to the vector store
		Advisor retrievalAugmentationAdvisor = RetrievalAugmentationAdvisor.builder()
				.queryTransformers(
						RewriteQueryTransformer.builder().chatClientBuilder(chatClientBuilder.build().mutate()).build())
				.documentRetriever(VectorStoreDocumentRetriever.builder().similarityThreshold(0.50)
						.vectorStore(pgVectorStore).build())
				.build();
		ChatClient chatClient = chatClientBuilder
				.defaultAdvisors(retrievalAugmentationAdvisor, new SimpleLoggerAdvisor()).build();
		ChatResponse response = chatClient.prompt().user(query).call().chatResponse();
		if (response != null)
			return response.getResult().getOutput().getText();
		else
			return "Unable to serve your request at this time!";
	}
}
