package io.github.lmcuong2k1.walletledger.rest;

import io.github.lmcuong2k1.walletledger.service.MessageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DefaultNotificationController {
    private final MessageService messageService;

    public DefaultNotificationController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/send")
    public String sendMessage(){
        return this.messageService.sendMessage();
    }
}
