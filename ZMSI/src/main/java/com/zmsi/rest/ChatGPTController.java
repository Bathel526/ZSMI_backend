package com.zmsi.rest;

import com.zmsi.data.UserPromptResponse;
import com.zmsi.data.completions.SearchRequest;
import com.zmsi.service.ChatGPTService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequestMapping("/v1/gpt")
@CrossOrigin(origins = "*")
public class ChatGPTController {

    private final ChatGPTService chatGPTService;

    public ChatGPTController(ChatGPTService chatGPTService) {
        this.chatGPTService = chatGPTService;
    }

    @PostMapping("/request")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<String> searchUsingGPT(@RequestBody SearchRequest searchRequest) {
        log.info("searchUsingGPT, query: {}", searchRequest.getQuery());
        String response = chatGPTService.processChatGPT(searchRequest.getQuery());

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("/embeddings")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Void> createEmbeddings() {
        log.info("STARTED METHOD createEmbeddings");
        chatGPTService.createEmbeddings();
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping("/userPrompt")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<UserPromptResponse> createUserPrompt(@RequestBody SearchRequest searchRequest) {
        log.info("createUserPrompt, query: {}", searchRequest.getQuery());
        UserPromptResponse response = chatGPTService.processUserPromptWithEmbeddings(searchRequest.getQuery());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
