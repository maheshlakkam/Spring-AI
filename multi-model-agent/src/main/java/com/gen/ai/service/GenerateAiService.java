package com.gen.ai.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.StreamingChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import reactor.core.Disposable;
import reactor.core.publisher.Flux;

@Service
public class GenerateAiService {
	Logger log = LoggerFactory.getLogger(GenerateAiService.class);

	@Autowired
	private StreamingChatModel openAiChatModelObj;

	@Autowired
	private StreamingChatModel ollamaChatModelObj;

	public Disposable chat(String query, String modelProvider) {
		StreamingChatModel chatModel = getUserSelectedModel(modelProvider);
		return process(query, chatModel);
	}

	private Disposable process(String query, StreamingChatModel chatModel) {
		Flux<ChatResponse> response = chatModel.stream(new Prompt(query));
		return response.subscribe(res -> {
			String content = res.getResult().getOutput().getText();
			log.info(content);
		});
	}

	private StreamingChatModel getUserSelectedModel(String modelProvider) {
		StreamingChatModel chatModel = modelProvider.equalsIgnoreCase("ollama") ? ollamaChatModelObj
				: openAiChatModelObj;
		return chatModel;
	}

}
