package com.example.customerassistant.controller;

import com.example.customerassistant.assistant.MyAgent;
import com.example.customerassistant.pojo.ChatForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * @author pengzhong
 * @since 2025/11/9
 */
@RestController
@RequestMapping("/my")
public class MyController {

    @Autowired
    private MyAgent myAgent;

    @PostMapping(value = "/chat", produces = "text/stream;charset=utf-8")
    public Flux<String> chat(@RequestBody ChatForm chatForm)  {
        return myAgent.chat(chatForm.getMemoryId(), chatForm.getMessage());
    }

}
