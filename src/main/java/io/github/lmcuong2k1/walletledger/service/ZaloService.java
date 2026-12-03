package io.github.lmcuong2k1.walletledger.service;


import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@Service("zalo")
@Lazy
public class ZaloService implements MessageService{

    @Override
    public ChannelMessage getChannelMessage(){
        return ChannelMessage.zalo;
    }
    @Override
    public String sendMessage(){
        return "Zalo Message is sending...";
    }

}
