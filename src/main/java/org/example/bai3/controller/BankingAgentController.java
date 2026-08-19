package org.example.bai3.controller;

import lombok.RequiredArgsConstructor;
import org.example.bai3.tool.BankTransferTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/agent")
@RequiredArgsConstructor
public class BankingAgentController {

    private final ChatClient chatClient;
    private final BankTransferTool bankTransferTool;


    @GetMapping("/chat")
    public Map<String, String> chat(@RequestParam(value = "prompt", defaultValue = "Chuyển 500000 VND từ tài khoản ACC-123 đến tài khoản 987654321 tại Vietcombank với nội dung trả tiền ăn") String prompt,
                                    @RequestParam int conversationId
    ) {
        ChatResponse response = chatClient.prompt(new Prompt(prompt))
                .tools(bankTransferTool)
                .advisors(advisorSpec -> advisorSpec.param("chat_memory_conversation_id", conversationId))
                .call().chatResponse();
        return Map.of("generation", response.getResult().getOutput().getText());
    }
}
