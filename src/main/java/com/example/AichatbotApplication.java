package com.example;

import com.example.service.OpenAIService;
import com.example.service.impl.OpenAiServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AichatbotApplication implements CommandLineRunner {

@Autowired
OpenAIService openAiService;

    public static void main(String[] args) {

        SpringApplication.run(AichatbotApplication.class, args);

    }

    @Override
    public void run(String... args) throws Exception {
        String ans= openAiService.getAnswer("What is ai in three bullet points?");
        IO.println(ans);

    }
}
