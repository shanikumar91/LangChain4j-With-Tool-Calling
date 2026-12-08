package com.example.service;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.TokenStream;
import dev.langchain4j.service.UserMessage;

public interface BotAssistant {
    @SystemMessage(fromResource = "ai-system-prompt.txt")
    TokenStream getResponse(@MemoryId Integer memoryId, @UserMessage String input);
}
