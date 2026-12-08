package com.example.service;
import com.example.dto.StudyPlan;
import com.example.tools.Calculator;
import com.example.tools.FileWriteTool;
import com.example.tools.TimeTool;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.ollama.OllamaStreamingChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.TokenStream;

import java.time.Duration;

public class ChatHelper {
    
    static StreamingChatModel chatModel = OllamaStreamingChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.2:latest")
                .timeout(Duration.ofMinutes(5))
                .temperature(0.7)
                .build();

    static BotAssistant botAssistant = AiServices.builder(BotAssistant.class)
            .streamingChatModel(chatModel)
            .chatMemoryProvider(memoryId -> MessageWindowChatMemory.withMaxMessages(10))
            .tools(new Calculator(), new TimeTool(), new FileWriteTool())
            .build();

    public static TokenStream getResponse(Integer conversationId, String input){
        return botAssistant.getResponse(conversationId, input);
    }

    public static StudyPlan prepareStudyPlan(String topic){
        ChatModel chatModel = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.2:latest")
                .timeout(Duration.ofMinutes(5))
                .temperature(0.7)
                .build();

        StudyPlannerAssistant studyPlanner = AiServices.create(StudyPlannerAssistant.class, chatModel);
        return studyPlanner.getStudyPlan(topic);

    }
}
