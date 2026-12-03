package io.github.lmcuong2k1.walletledger.rest;

import io.github.lmcuong2k1.walletledger.service.MessageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class NotificationController {
    private final Map<String, MessageService> services;

    //public NotificationController(@Qualifier(""))Qualifier để chọn một đối tượng cụ thể
    public NotificationController(Map<String, MessageService> services){
        this.services= services;
    }

    @GetMapping("/send/{type}")
    public String sendMessage(@PathVariable String type){
        MessageService service = services.get(type);
        if(service==null){
            return "Không hỗ trợ gửi Message dạng "+type+".";
        }
        return service.sendMessage();
    }

}
