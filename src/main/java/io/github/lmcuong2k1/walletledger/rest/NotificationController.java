package io.github.lmcuong2k1.walletledger.rest;

import io.github.lmcuong2k1.walletledger.service.MessageInterface;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class NotificationController {
    private final Map<String, MessageInterface> services;

    public NotificationController(Map<String,MessageInterface> services){
        this.services= services;
    }

    @GetMapping("/send/{type}")
    public String sendMessage(@PathVariable String type){
        MessageInterface service = services.get(type);
        if(service==null){
            return "Không hỗ trợ gửi Message dạng "+type+".";
        }
        return service.sendMessage();
    }

}
