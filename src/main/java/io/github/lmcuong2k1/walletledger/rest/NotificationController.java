package io.github.lmcuong2k1.walletledger.rest;

import io.github.lmcuong2k1.walletledger.service.ChannelMessage;
import io.github.lmcuong2k1.walletledger.service.MessageService;
import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@RestController
public class NotificationController {
    private final Map<ChannelMessage, MessageService> services = new EnumMap<>(ChannelMessage.class);

    //public NotificationController(@Qualifier("tên class chữ cái đầu viết thường"))Qualifier để chọn một đối tượng cụ thể

    public NotificationController(List<MessageService> services){
        for (MessageService messageService: services){
            this.services.put(messageService.getChannelMessage(),messageService);
        }
    }

    @GetMapping("/send/{type}")
    public String sendMessage(@PathVariable ChannelMessage type){
        MessageService service = services.get(type);
        if(service==null){
            return "Không hỗ trợ gửi Message dạng "+type+".";
        }
        return service.sendMessage();
    }

}
