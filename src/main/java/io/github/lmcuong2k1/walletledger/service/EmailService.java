package io.github.lmcuong2k1.walletledger.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@Service
@Primary
public class EmailService implements MessageService {
    @PostConstruct
    public void init(){
        System.out.println("Một Object của Email Service được tạo ra: "+getClass().getSimpleName());
    }

    @PreDestroy
    public void cleanup(){
        System.out.println("Dòng này được chạy trước khi Object của Email Service bị kill.");
    }


    @Override
    public ChannelMessage getChannelMessage(){
        return ChannelMessage.email;
    }

    @Override
    public String sendMessage(){
        return "Email Message is sending...";
    }
}
