package com.example.tools;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileWriteTool {
    @Tool("""
            Writes the given content to a file with the given name (filename must be with extension).
            """)
    public void writeToFile(
            @P("content to write to the file") String content,
            @P("name of the file to write to with extension") String fileName) throws IOException {
        System.out.println("Writing to file");
        System.out.println("fileName : " + fileName);
        System.out.println("content : " + content);
        Path path = Path.of("files/" + fileName);
        Files.createDirectories(path.getParent());
        FileWriter fileWriter = new FileWriter("files/" + fileName);
        try{
            fileWriter.write(content);
            fileWriter.close();
        }
        catch(Exception e){
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
