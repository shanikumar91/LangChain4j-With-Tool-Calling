package com.example.tools;

import dev.langchain4j.agent.tool.Tool;

import java.time.LocalDateTime;

public class TimeTool {
    @Tool
    public String getCurrentDateTime() {
        System.out.println("Getting current Date and Time");
        return LocalDateTime.now().toString();
    }
}
