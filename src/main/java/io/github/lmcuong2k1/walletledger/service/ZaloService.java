package io.github.lmcuong2k1.walletledger.service;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Component
@Service("zalo")
public class ZaloService implements MessageService{

    @PostConstruct
    public void init(){
        System.out.println("Tạo ra một Object của Zalo Service: "+getClass().getSimpleName());
    }

    @PreDestroy
    public void cleanup(){
        System.out.println("Dòng này được chạy trước khi bị Object của Zalo Service Destroy");
    }

    @Override
    public ChannelMessage getChannelMessage(){
        return ChannelMessage.zalo;
    }
    @Override
    public String sendMessage(){
        return "Zalo Message is sending...";
    }

}
