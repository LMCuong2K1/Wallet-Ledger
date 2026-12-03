package io.github.lmcuong2k1.walletledger.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@Service
@Primary
public class EmailService implements MessageService {

    @Override
    public ChannelMessage getChannelMessage(){
        return ChannelMessage.email;
    }

    @Override
    public String sendMessage(){
        return "Email Message is sending...";
    }
}
