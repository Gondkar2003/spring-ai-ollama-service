package com.example.springai.controller;

import com.example.springai.service.ChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam(value = "prompt") String prompt) {
        String htmlContent = chatService.generateHtmlResponse(prompt);

        return """
                <html>
                <head>
                    <style>
                        body {
                            font-family: 'Segoe UI', Arial, sans-serif;
                            line-height: 1.7;
                            max-width: 800px;
                            margin: 40px auto;
                            padding: 0 20px;
                            color: #2c3e50;
                            background-color: #fcfcfc;
                        }
                        h1, h2, h3 {
                            color: #1a252f;
                            margin-top: 25px;
                            margin-bottom: 15px;
                        }
                        h1 { border-bottom: 2px solid #ecf0f1; padding-bottom: 10px; }
                        h2 { border-bottom: 1px solid #ecf0f1; padding-bottom: 8px; }
                        p { margin-bottom: 1.5em; font-size: 16px; }
                        ul, ol { padding-left: 25px; margin-bottom: 1.5em; }
                        li { margin-bottom: 8px; font-size: 16px; }
                        strong { color: #000; font-weight: 600; }
                        code { background-color: #f1f2f6; padding: 2px 6px; border-radius: 4px; font-family: monospace; }
                    </style>
                </head>
                <body>
                    %s
                </body>
                </html>
               """.formatted(htmlContent);
    }
}
