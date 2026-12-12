package com.example.springai.service;

import com.vladsch.flexmark.html.HtmlRenderer;
import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.data.MutableDataSet;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;
    private final Parser parser;
    private final HtmlRenderer renderer;

    public ChatService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
        MutableDataSet options = new MutableDataSet();
        this.parser = Parser.builder(options).build();
        this.renderer = HtmlRenderer.builder(options).build();
    }

    public String generateHtmlResponse(String prompt) {
        String rawMarkdown = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        return renderer.render(parser.parse(rawMarkdown));
    }
}
