package controller;

import model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatController {

    // /app/sendMessage
    @MessageMapping("/sendMessage")
    @SendTo("/topics/messages")
    public  ChatMessage sendMessage (ChatMessage messgae){
        return messgae;
    }

    @GetMapping
    public String chat() {
        return "chat";
    }
}
