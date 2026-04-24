package com.example.springMCP;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringMCPApplication {

	public static void main(String[] args) {
        SpringApplication.run(SpringMCPApplication.class, args);
	}
    @Bean
    public ToolCallbackProvider userTool(HeroeService heroeService){
        return MethodToolCallbackProvider.builder().toolObjects(heroeService).build();
    }

}
