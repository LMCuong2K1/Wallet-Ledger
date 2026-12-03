package io.github.lmcuong2k1.walletledger.service;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@Service
public class EmailService implements MessageService {

    @Override
    public ChannelMessage getChannelMessage(){
        return ChannelMessage.EMAIL;
    }

    @Override
    public String sendMessage(){
        return "Email Message is sending...";
    }
}
