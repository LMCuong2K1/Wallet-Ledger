package io.github.lmcuong2k1.walletledger.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@Service("sms")
public class SMSService implements MessageService {
    @PostConstruct
    public void init(){
        System.out.println("Một Object của SMS Service được tạo ra: "+getClass().getSimpleName());
    }

    @PreDestroy
    public void cleanup(){
        System.out.println("Dòng này được chạy trước khi Object của SMS Service bị kill.");
    }


    @Override
    public ChannelMessage getChannelMessage() {
        return ChannelMessage.sms;
    }

    @Override
    public String sendMessage(){
        return "SMS Message is sending...";
    }
}
