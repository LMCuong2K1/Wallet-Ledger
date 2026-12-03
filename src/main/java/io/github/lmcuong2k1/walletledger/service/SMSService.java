package io.github.lmcuong2k1.walletledger.service;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@Service("sms")
public class SMSService implements MessageService {
    @Override
    public ChannelMessage getChannelMessage() {
        return ChannelMessage.SMS;
    }

    @Override
    public String sendMessage(){
        return "SMS Message is sending...";
    }
}
