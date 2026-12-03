package io.github.lmcuong2k1.walletledger.service;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@Service("email")
public class EmailService implements MessageInterface{

    @Override
    public String sendMessage(){
        return "Email Message is sending...";
    }
}
